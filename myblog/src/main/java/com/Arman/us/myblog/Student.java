package com.Arman.us.myblog;

public class Student {
    private String fullName;
    private String group;

    public Student(String fullName, String group) {
        this.fullName = fullName;
        this.group = group;
    }

    // Геттеры
    public String getFullName() {
        return fullName;
    }

    public String getGroup() {
        return group;
    }
}
