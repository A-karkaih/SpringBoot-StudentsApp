package com.students.students_app.students;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class StudentMapperTest {
    @BeforeAll
    static void beforeAll() {
        System.out.println("Before all methods");
    }

    @BeforeEach
    void setUp() {
        System.out.println("Before each method");
    }

    @AfterEach
    void tearDown() {
        System.out.println("After each method");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("After all methods");
    }

    @Test
    public void  testMethod(){
        System.out.println ("My first test method");
    }

    @Test
    public void  testMethod1(){
        System.out.println("My first test method2");
    }

}