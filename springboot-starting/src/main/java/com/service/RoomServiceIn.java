package com.service;

import dto.RoomDto;
import java.util.List;

public interface RoomServiceIn {
    RoomDto createRoom(RoomDto roomDto);
    RoomDto getRoomById(Long id);
    List<RoomDto> getAllRooms();
    RoomDto updateRoom(Long id, RoomDto roomDto);
    void deleteRoom(Long id);
    List<RoomDto> getAvailableRoomsInCity(String city);
    List<RoomDto> getRoomsByHotelId(Long hotelId);
}