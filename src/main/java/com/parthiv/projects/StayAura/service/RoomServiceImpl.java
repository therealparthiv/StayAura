package com.parthiv.projects.StayAura.service;

import com.parthiv.projects.StayAura.dto.RoomDto;
import com.parthiv.projects.StayAura.entity.Hotel;
import com.parthiv.projects.StayAura.entity.Room;
import com.parthiv.projects.StayAura.exception.ResourceNotFoundException;
import com.parthiv.projects.StayAura.repository.HotelRepository;
import com.parthiv.projects.StayAura.repository.InventoryRepository;
import com.parthiv.projects.StayAura.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService {
    private final InventoryRepository inventoryRepository;

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;

    @Override
    public RoomDto createNewRoom(Long hotelId, RoomDto roomDto) {
        log.info("Creating a new room in hotel with ID: {}", hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with ID: " + hotelId));

        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);
        room = roomRepository.save(room);


        if(hotel.getActive()){
            inventoryService.initializeRoomForAYear(room);
        }

        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
        log.info("Getting all rooms in hotel with ID: {}", hotelId);
        Hotel hotel = hotelRepository
                .findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with ID: " + hotelId));
        return hotel.getRooms()
                .stream()
                .map((element) -> modelMapper.map(element, RoomDto.class))
                .collect(Collectors.toList());
    }



    @Override
    public RoomDto getRoomById(Long hotelId, Long roomId) {
        log.info("Getting room with ID: {} for hotel ID: {}", roomId, hotelId);

        // This query ensures the room actually belongs to the hotel in the URL
        Room room = roomRepository.findByIdAndHotelId(roomId, hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room not found with ID: " + roomId + " in Hotel: " + hotelId));

        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    @Transactional
    public void deleteRoomById(Long hotelId, Long roomId) {
        log.info("Deleting the room with ID: {} from hotel: {}", roomId, hotelId);

        // Validate that the room exists AND belongs to this hotel
        Room room = roomRepository.findByIdAndHotelId(roomId, hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Room not found with ID: " + roomId + " in Hotel: " + hotelId));

        inventoryService.deleteAllFutureInventories(room);
        roomRepository.deleteById(roomId);

    }

    @Override
    public RoomDto updateRoomById(Long hotelId, Long roomId, RoomDto roomDto) {
        return null;
    }
}