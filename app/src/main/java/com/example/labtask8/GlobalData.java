package com.example.labtask8;

public class GlobalData {
    public static String name = null;
    public static String username = null;
    public static String password = null;
    public static String email = null;
    public static String gender = null;

    public static boolean hasSignedUp() {
        return username != null && password != null;
    }
}