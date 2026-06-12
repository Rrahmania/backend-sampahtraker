package org.example.backendsampahtraker.repository;

import org.example.backendsampahtraker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}