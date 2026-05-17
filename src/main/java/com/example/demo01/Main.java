package com.example.demo01;

public class Main {
    public static void main(String[] args) {
        Salutation salutationVn = (person, message) -> {
            System.out.println(person + ": " + message + ". FROM VN WITH LOVE");
        };
        salutationVn.sayHello("Nam", "Dit me may");
    }
}