package com.example.hotel_booking.repository;

import com.example.hotel_booking.entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByGuestId(Long guestId);

    List<Booking> findByRoomId(Long roomId);

    long countByStatus(BookingStatus status);

    @Query("""
        SELECT r FROM Room r WHERE r.id NOT IN (
            SELECT b.room.id FROM Booking b
            WHERE b.checkIn <= :end AND b.checkOut >= :start
        )
    """)
    List<Room> findAvailableRooms(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end
    );
}
