package com.example.foodchoice.Models;

public class Rec_Type {

    public int id;
    public  String name;

    public Rec_Type(int id) {
        this.id = id;
    }

    public Rec_Type(String name) {
        this.name = name;
    }

    public Rec_Type(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
