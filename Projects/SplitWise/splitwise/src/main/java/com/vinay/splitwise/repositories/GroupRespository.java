package com.vinay.splitwise.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vinay.splitwise.models.Group;

@Repository 
public interface GroupRespository extends JpaRepository<Group, Long> {
    @Override
    Optional<Group> findById(Long id);
}
