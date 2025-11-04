package com.service;

import com.entity.Hotel;
import com.entity.Room;
import com.exception.RoomNotFound;
import com.repository.HotelRepository;
import com.repository.RoomRepository;
import dto.RoomDto;
import org.springframework.transaction.annotation.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RoomService implements RoomServiceIn {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public RoomService(RoomRepository roomRepository, HotelRepository hotelRepository, ModelMapper modelMapper) {
        this.roomRepository = roomRepository;
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public RoomDto createRoom(RoomDto roomDto) {
        // Find the hotel by ID
        Hotel hotel = hotelRepository.findById(roomDto.getHotelId())
                .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + roomDto.getHotelId()));

        // Create a new Room entity
        Room room = new Room();
        room.setRoomnumber(roomDto.getRoomnumber());
        room.setPrice(roomDto.getPrice());
        room.setAvailable(roomDto.isAvailable());
        room.setHotel(hotel);
        room.setRoomtype(roomDto.getRoomtype());

        // Save the room
        Room savedRoom = roomRepository.save(room);

        // Return mapped DTO
        return convertToDto(savedRoom);
    }

    @Override
    @Transactional(readOnly = true)
    public RoomDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFound("Room not found with id: " + id));
        return convertToDto(room);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDto> getAllRooms() {
        List<Room> rooms = roomRepository.findAll();
        return rooms.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto updateRoom(Long id, RoomDto roomDto) {
        Room existingRoom = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFound("Room not found with id: " + id));

        // Update fields
        existingRoom.setRoomnumber(roomDto.getRoomnumber());
        existingRoom.setPrice(roomDto.getPrice());
        existingRoom.setAvailable(roomDto.isAvailable());
        existingRoom.setRoomtype(roomDto.getRoomtype());

        // Update hotel if changed
        if (!existingRoom.getHotel().getId().equals(roomDto.getHotelId())) {
            Hotel hotel = hotelRepository.findById(roomDto.getHotelId())
                    .orElseThrow(() -> new RuntimeException("Hotel not found with id: " + roomDto.getHotelId()));
            existingRoom.setHotel(hotel);
        }

        Room updatedRoom = roomRepository.save(existingRoom);
        return convertToDto(updatedRoom);
    }

    @Override
    public void deleteRoom(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RoomNotFound("Room not found with id: " + id));
        roomRepository.delete(room);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDto> getAvailableRoomsInCity(String city) {
        List<Room> rooms = roomRepository.findAvailableRoomsInCity(city);
        return rooms.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomDto> getRoomsByHotelId(Long hotelId) {
        List<Room> rooms = roomRepository.findByHotel_Id(hotelId);
        return rooms.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private RoomDto convertToDto(Room room) {
        RoomDto roomDto = modelMapper.map(room, RoomDto.class);
        roomDto.setHotelId(room.getHotel().getId());
        return roomDto;
    }
}