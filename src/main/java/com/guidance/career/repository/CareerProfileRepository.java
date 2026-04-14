package com.guidance.career.repository;

import com.guidance.career.domain.CareerProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareerProfileRepository extends JpaRepository<CareerProfile, Long> {
}
