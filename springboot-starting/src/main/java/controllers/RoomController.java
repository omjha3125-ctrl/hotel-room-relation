package controllers;

import com.service.RoomServiceIn;
import dto.RoomDto;
import jakarta.validation.Valid;
import com.entity.Room;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomServiceIn roomService;
    // Alternative approach using ModelMapper directly in controller
    private final ModelMapper modelMapper;

    @Autowired
    public RoomController(RoomServiceIn roomService, ModelMapper modelMapper) {
        this.roomService = roomService;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    public ResponseEntity<RoomDto> createRoom(@Valid @RequestBody RoomDto roomDto) {
        RoomDto createdRoom = roomService.createRoom(roomDto);
        return new ResponseEntity<>(createdRoom, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomDto>> getAllRooms() {
        List<RoomDto> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable Long id) {
        RoomDto room = roomService.getRoomById(id);
        return ResponseEntity.ok(room);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomDto> updateRoom(@PathVariable Long id, @Valid @RequestBody RoomDto roomDto) {
        RoomDto updatedRoom = roomService.updateRoom(id, roomDto);
        return ResponseEntity.ok(updatedRoom);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available/{city}")
    public ResponseEntity<List<RoomDto>> getAvailableRoomsInCity(@PathVariable String city) {
        List<RoomDto> rooms = roomService.getAvailableRoomsInCity(city);
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<RoomDto>> getRoomsByHotelId(@PathVariable Long hotelId) {
        List<RoomDto> rooms = roomService.getRoomsByHotelId(hotelId);
        return ResponseEntity.ok(rooms);
    }

    // ALTERNATIVE APPROACH: ModelMapper methods for converting between entities and DTOs
    // These methods can be used if you want to handle mapping directly in the controller
    // instead of in the service layer
    
    /**
     * Converts a Room entity to RoomDto using ModelMapper
     * @param room The Room entity to convert
     * @return RoomDto instance
     */
    private RoomDto convertToDto(Room room) {
        return modelMapper.map(room, RoomDto.class);
    }

    /**
     * Converts a RoomDto to Room entity using ModelMapper
     * @param roomDto The RoomDto to convert
     * @return Room entity instance
     */
    private Room convertToEntity(RoomDto roomDto) {
        return modelMapper.map(roomDto, Room.class);
    }
}