package com.profiles.profiles.repository;

import com.profiles.profiles.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
