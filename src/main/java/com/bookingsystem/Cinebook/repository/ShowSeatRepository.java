
package com.bookingsystem.Cinebook.repository;

import com.bookingsystem.Cinebook.model.ShowSeat;
import com.bookingsystem.Cinebook.model.SeatStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowSeatRepository
        extends JpaRepository<ShowSeat, Long> {

    List<ShowSeat> findByShowId(Long showId);

    List<ShowSeat> findByShowIdAndStatus(
            Long showId, SeatStatus status
    );
}
