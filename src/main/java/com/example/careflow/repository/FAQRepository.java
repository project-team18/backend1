package com.example.careflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careflow.models.FAQ;
@Repository
public interface FAQRepository extends JpaRepository<FAQ, Long>{

}
