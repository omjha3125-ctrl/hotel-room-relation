package com.service;


import com.entity.Hotel;
import com.exception.HotelNotFound;
import com.repository.HotelRepository;
import dto.HotelDto;
import org.springframework.transaction.annotation.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@Transactional
public class HotelService implements HotelServiceIn{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;



    @Autowired
    public HotelService(HotelRepository hotelRepository, ModelMapper modelMapper) {
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public HotelDto createHotel(HotelDto hoteldto) {
        Hotel hotel=modelMapper.map(hoteldto, Hotel.class);
        Hotel savedHotel=hotelRepository.save(hotel);
        return modelMapper.map(savedHotel,HotelDto.class);
    }

    @Override
    @Transactional
    public HotelDto getHotelBYId(Long id) {
        Hotel hotel=hotelRepository.findById(id).orElseThrow(()->new HotelNotFound("Hotel not Found " + id));
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    @Transactional
    public List<HotelDto> getAllHotels() {
        List<Hotel>hotels=hotelRepository.findAll();
        return hotels.stream().map(hotel->modelMapper.map(hotel, HotelDto.class)).collect(Collectors.toList());
    }

    @Override
    public HotelDto updateHotel(Long id, HotelDto hotelDto) {
        Hotel existingHotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFound("Hotel not found with id: " + id));

        existingHotel.setName(hotelDto.getName());
        existingHotel.setAddress(hotelDto.getAddress());
        existingHotel.setState(hotelDto.getState());

        Hotel updatedHotel = hotelRepository.save(existingHotel);
        return modelMapper.map(updatedHotel, HotelDto.class);
    }

    @Override
    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFound("Hotel not found with id: " + id));
        hotelRepository.delete(hotel);

    }

    @Override
    public List<HotelDto> getHotelsByCity(String City) {
        List<Hotel> hotels = hotelRepository.findByCity(City);
        return hotels.stream()
                .map(hotel -> modelMapper.map(hotel, HotelDto.class))
                .collect(Collectors.toList());
    }


//
//    public List<Hotel> getAllHotels(){
//        return hotelRepository.findAll();
//
//    }
//    public Optional<Hotel> getHotelById(Long id){
//        return hotelRepository.findById(id);
//    }
//
//    @Transactional
//    public Hotel createHotel(Hotel hotel){
//        if(hotelRepository.existByName(hotel.getName())){
//            throw new RuntimeException("HOTEL ALREADY PRESENT WITH NAME -> " + hotel.getName());
//        }
//        return hotelRepository.save(hotel);
//    }
//
//    @Transactional
//
//    public boolean deleteHotel(Long id){
//        return hotelRepository.findById(id).map(hotel -> {
//            hotelRepository.delete(id);
//        return true;
//        }).orElse(false);
//    }
//
//
//
//    @Transactional
//    public Optional<Hotel> updateHotel(Long id, Hotel hoteldetails){
//        return hotelRepository.findById(id).map(hotel -> {
//            hotel.setAddress(hoteldetails.getAddress());
//            hotel.setId(hoteldetails.getId());
//            hotel.setName(hoteldetails.getName());
//            hotel.setState(hoteldetails.getState());
//
//            return hotelRepository.save(hotel);
//
//
//        });
//
//
//    }
//
//    public List<Hotel> SearchHotelByCity(String city){
//        return hotelRepository.findByCity(city);
//    }
//    public List<Hotel> SearchHotelByState(String State){
//        return hotelRepository.findByState(State);
//    }
//
//    public List<Hotel> searchHotelByName(String name){
//        return hotelRepository.findByName(name);
//    }
//



}