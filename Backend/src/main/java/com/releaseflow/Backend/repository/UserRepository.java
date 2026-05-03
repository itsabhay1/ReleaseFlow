package com.releaseflow.Backend.repository;

import com.releaseflow.Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;



@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // fund by email
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
