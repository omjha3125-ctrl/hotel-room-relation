package com.repository;

import com.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel,Long> {
//    Optional<Hotel> findById(Long id);
    List<Hotel>findByCity(String city);
//    List<Hotel>findByState(String State);
//    List<Hotel>findByName(String name);
////     Hotel save(Hotel hotel);
//    boolean existByName(String name);
//
//
//    void delete(Long id);
}