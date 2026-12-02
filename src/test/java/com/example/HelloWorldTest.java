package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HelloWorldTest {

    HelloWorld obj = new HelloWorld();

    @Test
    public void testHello() {
        assertEquals("Hello World", obj.sayHello());
    }

    @Test
    public void testGreeting() {
        assertEquals("Hello DevOps", obj.greet("DevOps"));
    }

    @Test
    public void testAddition() {
        assertEquals(30, obj.add(10, 20));
    }

    @Test
    public void testAdditionNegative() {
        assertEquals(-10, obj.add(-20, 10));
    }
}
