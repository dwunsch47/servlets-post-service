package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.exception.NotFoundException;
import ru.netology.model.InternalPost;
import ru.netology.model.Post;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class PostRepositoryImpl implements PostRepository {
    ConcurrentHashMap<Long, InternalPost> idToPost;
    AtomicLong idCounter;

    public PostRepositoryImpl() {
        idToPost = new ConcurrentHashMap<>();
        idCounter = new AtomicLong(0);
    }

    public List<Post> all() {
        return idToPost.values().stream()
                .filter(post -> !post.isDeleted())
                .map(InternalPost::getPost)
                .collect(Collectors.toList());
    }

    public Optional<Post> getById(long id) {
        InternalPost iPost = idToPost.get(id);
        if (iPost != null && !iPost.isDeleted()) {
            return Optional.of(iPost.getPost());
        }
        throw new NotFoundException();
    }

    public Post save(Post post) {
        if (post == null) return null;

        InternalPost iPost = new InternalPost(post);
        InternalPost localIPost = idToPost.get(iPost.getPost().getId());

        if (iPost.getPost().getId() == 0 || localIPost == null) {
            long currentId = idCounter.addAndGet(1);
            iPost.getPost().setId(currentId);
            idToPost.put(currentId, iPost);
        } else {
            if (localIPost.isDeleted()) {
                throw new NotFoundException();
            }
            idToPost.put(iPost.getPost().getId(), iPost);
        }
        return iPost.getPost();
    }

    public void removeById(long id) {
        if (idToPost.contains(id)) {
            idToPost.get(id).markForDeletion();
        }
    }
}