
package com.bookingsystem.Cinebook.repository;

import com.bookingsystem.Cinebook.model.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {

    List<Screen> findByTheatreId(Long theatreId);

    boolean existsByTheatreIdAndScreenNumber(
            Long theatreId, String screenNumber);
}
