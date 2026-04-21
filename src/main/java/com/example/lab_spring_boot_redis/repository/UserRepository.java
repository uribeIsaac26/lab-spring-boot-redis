package com.example.lab_spring_boot_redis.repository;

import com.example.lab_spring_boot_redis.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
}
