package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa User
public class User {

    @BsonId
    private ObjectId id;
    private String username;
    private String passwordHash;
    private String role;
    private boolean active;

    public User() {}

    // Konstruktor
    public User(String username, String passwordHash, String role, boolean active) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.active = active;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public String getUsername() {
        return username;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public String getRole() {
        return role;
    }
    public boolean isActive() {
        return active;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    // Tekstualni prikaz korisnika
    @Override
    public String toString() {
        return "User{id=" + id + ", username='" + username + "', role= '" + role + "', active= " + active + "}";
    }

}



