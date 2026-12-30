package com.example.fileapproval.repository;

import com.example.fileapproval.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {

}