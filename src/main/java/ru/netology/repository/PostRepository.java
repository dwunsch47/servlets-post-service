package ru.netology.repository;

import ru.netology.model.Post;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

// Stub
public class PostRepository {
  ConcurrentHashMap<Long, Post> idToPost;
  AtomicLong idCounter;

  public PostRepository() {
    idToPost = new ConcurrentHashMap<>();
    idCounter = new AtomicLong(0);
  }

  public List<Post> all() {
    return new ArrayList<>(idToPost.values());
  }

  public Optional<Post> getById(long id) {
    return Optional.ofNullable(idToPost.get(id));
  }

  public Post save(Post post) {
    if (post == null) return null;

    if (post.getId() == 0 || !idToPost.contains(post.getId())) {
      long currentId = idCounter.addAndGet(1);
      post.setId(currentId);
      idToPost.put(currentId, post);
    } else {
      idToPost.put(post.getId(), post);
    }
    return post;
  }

  public void removeById(long id) {
    idToPost.remove(id);
  }
}
