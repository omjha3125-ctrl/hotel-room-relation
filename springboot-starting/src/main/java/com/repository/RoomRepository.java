package com.repository;

import com.entity.Hotel;
import com.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room,Long> {

    List<Room> findByHotel_Id(Long id);
//    List<Room>findByHotelIdAndAvailable(Long Hotelid,boolean available);
//    List<Room>findByPricePerNightBetween(BigDecimal minprice,BigDecimal maxPrice);

    @Query("SELECT r FROM Room r JOIN r.hotel h WHERE h.city= :city AND r.available=true")
    List<Room>findAvailableRoomsInCity(@Param("city") String city);
//
//    @Query("SELECT COUNT(r) FROM Room r WHERE r.hotel.id = :hotelId AND r.available=true")
//    long countAvailableRooms(@Param("hotelId") Long hotelId);




}