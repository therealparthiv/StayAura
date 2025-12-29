package com.parthiv.projects.StayAura.service;

import com.parthiv.projects.StayAura.dto.HotelDto;
import com.parthiv.projects.StayAura.entity.Hotel;
import com.parthiv.projects.StayAura.entity.Room;
import com.parthiv.projects.StayAura.exception.ResourceNotFoundException;
import com.parthiv.projects.StayAura.repository.HotelRepository;
import com.parthiv.projects.StayAura.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{
    private final RoomRepository roomRepository;

    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("Creating a new hotel with name: {}", hotelDto.getName());
        Hotel hotel= modelMapper.map(hotelDto, Hotel.class);
        hotel.setActive(false);
        hotel= hotelRepository.save(hotel);
        log.info("Created a new Hotel with id: {}", hotelDto.getId());
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("Trying to retrieve Hotel with id : {}", id);
        Hotel hotel=hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id: {}" +id));
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
        log.info("Trying to update Hotel with id : {}", id);
        Hotel oldHotel=hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id: {}" +id));
        modelMapper.map(hotelDto, oldHotel);
        oldHotel.setId(id);
        Hotel savedHotel= hotelRepository.save(oldHotel);
        return modelMapper.map(savedHotel, HotelDto.class);
    }

    @Override
    @Transactional
    public void deleteHotelById(Long id) {
        log.info("Deleting Hotel with id : {}", id);
        Hotel hotel=hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id: {}" +id));

        for(Room room: hotel.getRooms()){
            inventoryService.deleteAllFutureInventories(room);
            roomRepository.deleteById(room.getId());
        }

        hotelRepository.deleteById(id);
    }

    @Override
    public void activateHotel(Long hotelId) {
        log.info("Trying to activate Hotel with id : {}", hotelId);
        Hotel hotel=hotelRepository
                .findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id: {}" +hotelId));

        hotel.setActive(true);

        //Assuming only do it once

        for(Room room: hotel.getRooms()){
            inventoryService.initializeRoomForAYear(room);
        }
    }
}
