package com.example.usermessaging;

import org.springframework.data.jpa.repository.JpaRepository;

interface UserRepository extends JpaRepository<StoredUser, String> {
}
