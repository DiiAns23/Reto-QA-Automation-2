package com.saucedemo.automation.utils;

public class TestEnvironment {

    public static String username() {
        return System.getenv("SAUCE_USERNAME");
    }

    public static String password() {
        return System.getenv("SAUCE_PASSWORD");
    }
}
