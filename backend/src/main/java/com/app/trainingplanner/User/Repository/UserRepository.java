package com.app.trainingplanner.User.Repository;

import com.app.trainingplanner.User.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    boolean existsByEmail(String email);
    boolean existsByUserName(String userName);
}
