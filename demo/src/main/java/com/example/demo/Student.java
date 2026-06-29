package com.example.demo;

public class Student {
    private int id;
    private String name;
    private int score;
    private String email;
    public Student() {};
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getScore() {
        return score;
    }
    public String getEmail() {
        return email;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setId(int id) {
        this.id = id;
    }
}

