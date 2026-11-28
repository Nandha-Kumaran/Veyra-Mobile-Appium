package com.veyra.mobile.data;

/** Accounts built into the demo app. */
public record User(String username, String password) {

    public static final User STANDARD = new User("bod@example.com", "10203040");
    public static final User LOCKED_OUT = new User("alice@example.com", "10203040");
}
