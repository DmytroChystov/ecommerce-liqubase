package com.example.ecommerceliquibase.repository;

import com.example.ecommerceliquibase.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
