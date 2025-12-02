package com.example;

public class SecondExample {

    public static void main(String[] args) {
        System.out.println(buildMessage("Sonar"));
        System.out.println(buildMessage("Jenkins")); // Codice duplicato (ripetuto)
    }

    public static String buildMessage(String name) {
        String result = "";

        for(int i = 0; i < 5; i++) {
            result = result + "Hello " + name + "!"; // Concatenazione in loop -> Issue Sonar
        }

        return result;
    }
}
