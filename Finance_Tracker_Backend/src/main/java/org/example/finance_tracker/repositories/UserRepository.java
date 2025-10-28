package org.example.finance_tracker.repositories;

import jakarta.validation.constraints.NotNull;
import org.example.finance_tracker.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>{

   Optional<User> findByEmail(@NotNull(message = "The email cannot be blank") String email);
}
