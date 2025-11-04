package com.service;

import dto.HotelDto;

import java.util.List;

public interface HotelServiceIn {
HotelDto createHotel(HotelDto hoteldto);
HotelDto getHotelBYId(Long id);
List<HotelDto>getAllHotels();
HotelDto updateHotel(Long id, HotelDto hotelDto);
void deleteHotel(Long id);
List<HotelDto> getHotelsByCity(String City);
}