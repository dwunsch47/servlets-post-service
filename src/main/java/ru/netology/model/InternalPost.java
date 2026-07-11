package ru.netology.model;

public class InternalPost {
    Post normalPost;
    boolean isDeleted = false;

    public InternalPost(Post post) {
        this.normalPost = post;
    }

    public void markForDeletion() {
        isDeleted = true;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public Post getPost() {
        return normalPost;
    }
}
