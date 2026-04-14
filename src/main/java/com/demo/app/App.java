package com.demo.app;

import com.google.gson.Gson;

public class App {
    public static void main(String[] args) {

        Gson gson = new Gson();

        String data = "Hello Maven External Library";

        System.out.println(gson.toJson(data));
    }
}