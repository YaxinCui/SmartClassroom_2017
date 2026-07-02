package com.example.cuistar.test1.bean;

import cn.bmob.v3.BmobObject;

/**
 * Created by Cui Star on 2017/7/25.
 */

public class Comment extends BmobObject{
    private Post post;
    private String classNum;
    private String content;
    private User author;

    public Comment(User author, String content, String classNum, Post post){
        this.author=author;
        this.content=content;
        this.classNum=classNum;
        this.post=post;
    }
    public Comment(){}

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public String getClassNum() {
        return classNum;
    }

    public void setClassNum(String classNum) {
        this.classNum = classNum;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }
}

