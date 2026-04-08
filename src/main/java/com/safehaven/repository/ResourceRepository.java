package com.safehaven.repository;

import com.safehaven.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    // You can add custom search methods here later, 
    // like finding resources by category.
}