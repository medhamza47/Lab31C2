package com.example.usermessaging;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
class StoredUser {
    @Id
    @Column(length = 100)
    private String userId;

    @Column(nullable = false, length = 120)
    private String userName;

    protected StoredUser() {
    }

    StoredUser(String userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }
}
