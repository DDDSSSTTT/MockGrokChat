package com.mockgrok.chattoy.model;

import java.util.UUID;

public class User {
    private String id;
    private String displayName;

    public User() {}

    public User(String displayName) {
        this.id = "u_" + UUID.randomUUID();
        this.displayName = displayName;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
}
