package com.synergy.travel.notes.repository;

import com.synergy.travel.notes.entity.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TravelRepository extends JpaRepository<Travel, Long> {

    Optional<Travel> findByUserNameAndTitle(String userName, String title);

    // Additional query methods can be added here
}
