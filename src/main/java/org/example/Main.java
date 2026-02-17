package org.example;

import com.github.javafaker.*;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker();
        Address address = faker.address();
        for (int i = 0; i < 10; i++) {
            System.out.println(address.state());
        }
    }
}
