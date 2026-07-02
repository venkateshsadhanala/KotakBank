package com.example.KotakBank.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.KotakBank.dao.KotakEntity;

@Repository
public interface KotakRepo extends JpaRepository<KotakEntity, Integer>{

}
