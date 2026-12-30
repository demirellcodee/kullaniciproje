package com.example.fileapproval.repository;

import com.example.fileapproval.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    List<User> findByCompanyId(Long companyId);

    boolean existsByEmailAndIdNot(String email, Long id);
}