package controllers;

import dto.HotelDto;
import com.service.HotelServiceIn;
import jakarta.validation.Valid;
import com.entity.Hotel;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

    private final HotelServiceIn hotelService;
    // Alternative approach using ModelMapper directly in controller
    private final ModelMapper modelMapper;

    @Autowired
    public HotelController(HotelServiceIn hotelService, ModelMapper modelMapper) {
        this.hotelService = hotelService;
        this.modelMapper = modelMapper;
    }

    @PostMapping
    public ResponseEntity<HotelDto> createHotel(@Valid @RequestBody HotelDto hotelDto) {
        HotelDto createdHotel = hotelService.createHotel(hotelDto);
        return new ResponseEntity<>(createdHotel, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HotelDto>> getAllHotels() {
        List<HotelDto> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelDto> getHotelById(@PathVariable Long id) {
        HotelDto hotel = hotelService.getHotelBYId(id);
        return ResponseEntity.ok(hotel);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelDto> updateHotel(@PathVariable Long id, @Valid @RequestBody HotelDto hotelDto) {
        HotelDto updatedHotel = hotelService.updateHotel(id, hotelDto);
        return ResponseEntity.ok(updatedHotel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-city")
    public ResponseEntity<List<HotelDto>> getHotelsByCity(@RequestParam String city) {
        List<HotelDto> hotels = hotelService.getHotelsByCity(city);
        return ResponseEntity.ok(hotels);
    }

    // ALTERNATIVE APPROACH: ModelMapper methods for converting between entities and DTOs
    // These methods can be used if you want to handle mapping directly in the controller
    // instead of in the service layer
    
    /**
     * Converts a Hotel entity to HotelDto using ModelMapper
     * @param hotel The Hotel entity to convert
     * @return HotelDto instance
     */
    private HotelDto convertToDto(Hotel hotel) {
        return modelMapper.map(hotel, HotelDto.class);
    }

    /**
     * Converts a HotelDto to Hotel entity using ModelMapper
     * @param hotelDto The HotelDto to convert
     * @return Hotel entity instance
     */
    private Hotel convertToEntity(HotelDto hotelDto) {
        return modelMapper.map(hotelDto, Hotel.class);
    }
}