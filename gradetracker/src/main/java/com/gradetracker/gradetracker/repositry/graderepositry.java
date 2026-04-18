package com.gradetracker.gradetracker.repositry;

import com.gradetracker.gradetracker.entity.studententity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface graderepositry extends JpaRepository<studententity, Long> {

    Optional<studententity> findById(Long Id);




}
