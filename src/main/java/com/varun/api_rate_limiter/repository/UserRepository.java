package com.varun.api_rate_limiter.repository;

import com.varun.api_rate_limiter.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByApiKey(String apiKey);

}