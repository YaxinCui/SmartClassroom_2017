package com.example.cuistar.test1.bean;

import android.content.Context;

import java.io.Serializable;

/**
 * Created by Cui Star on 2017/9/24.
 */

public class Building implements Serializable{
    private String name;
    private int id;
    private int array;

    public Building(int id, String name, int array){
        this.id = id;
        this.name = name;
        this.array = array;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getArray() {
        return array;
    }

    public void setArray(int array) {
        this.array = array;
    }
    @Override
    public String toString(){
        return name;
    }
}
