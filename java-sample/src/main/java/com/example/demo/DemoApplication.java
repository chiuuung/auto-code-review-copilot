package com.example.demo;

import com.example.demo.controller.UserController;
import com.example.demo.service.UserService;

public class DemoApplication {
    public static void main(String[] args) {
        UserService service = new UserService();
        UserController controller = new UserController(service);
        System.out.println("Sandbox up. Users: " + controller.listUsers().size());
    }
}