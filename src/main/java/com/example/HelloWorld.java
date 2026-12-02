package com.example;

public class HelloWorld {

    public String sayHello() {
        return "Hello World";
    }

    public String greet(String name) {
        return "Hello " + name;
    }

    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        HelloWorld obj = new HelloWorld();

        System.out.println(obj.sayHello());
        System.out.println(obj.greet("DevOps"));
        System.out.println("Addition: " + obj.add(10, 20));
    }
}
