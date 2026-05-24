package com.example.loginregisterapp;

public class Post {
    private String author;
    private String date;
    private String content;
    private String avatarUrl;
    private boolean isHidden;

    public Post(String author, String date, String content, String avatarUrl) {
        this.author = author;
        this.date = date;
        this.content = content;
        this.avatarUrl = avatarUrl;
        this.isHidden = false;
    }

    public String getAuthor() {
        return author;
    }

    public String getDate() {
        return date;
    }

    public String getContent() {
        return content;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public boolean isHidden() {
        return isHidden;
    }

    public void setHidden(boolean hidden) {
        isHidden = hidden;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }
}
