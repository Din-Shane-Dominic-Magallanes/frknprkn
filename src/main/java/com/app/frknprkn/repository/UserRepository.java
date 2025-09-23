package com.app.frknprkn.repository;

import com.app.frknprkn.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
