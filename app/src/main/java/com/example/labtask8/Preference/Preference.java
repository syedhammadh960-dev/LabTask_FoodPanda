package com.example.labtask8.Preference;


import android.content.Context;
import android.content.SharedPreferences;

public class Preference {

    private static final String PREF_NAME = "UserPrefs";
    private static final String KEY_NAME = "name";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_GENDER = "gender";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    public Preference(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    // Save user data
    public void saveUser(String name, String username, String password, String email, String gender) {
        editor.putString(KEY_NAME, name);
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_PASSWORD, password);
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_GENDER, gender);
        editor.apply();
    }

    // Getters
    public String getName() {
        return sharedPreferences.getString(KEY_NAME, null);
    }

    public String getUsername() {
        return sharedPreferences.getString(KEY_USERNAME, null);
    }

    public String getPassword() {
        return sharedPreferences.getString(KEY_PASSWORD, null);
    }

    public String getEmail() {
        return sharedPreferences.getString(KEY_EMAIL, null);
    }

    public String getGender() {
        return sharedPreferences.getString(KEY_GENDER, null);
    }

    // Check if user exists
    public boolean hasUser() {
        return getUsername() != null && getPassword() != null;
    }

    // Validate credentials
    public boolean validateCredentials(String username, String password) {
        String savedUsername = getUsername();
        String savedPassword = getPassword();
        return savedUsername != null && savedPassword != null
                && savedUsername.equals(username) && savedPassword.equals(password);
    }

    // Clear all data
    public void clearUser() {
        editor.clear();
        editor.apply();
    }
}