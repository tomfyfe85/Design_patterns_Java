package com.MoshDesignPatterns;

public class User {
    //Fields (Attributes)
    public String name;

    //Constructor
    public User(String name) {
        this.name = name;
    }

    //Methods
    public void sayHello() {
        System.out.println("Hi " + name);
    }
}
