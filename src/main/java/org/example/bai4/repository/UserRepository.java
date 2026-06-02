package org.example.bai4.repository;

import org.example.bai4.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Tìm người dùng theo username.
     * Spring Data JPA tự động tạo câu truy vấn dựa trên tên phương thức.
     */
    Optional<User> findByUsername(String username);
}
