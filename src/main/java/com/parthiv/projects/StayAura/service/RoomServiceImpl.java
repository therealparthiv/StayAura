package com.parthiv.projects.StayAura.service;

import com.parthiv.projects.StayAura.dto.RoomDto;
import com.parthiv.projects.StayAura.entity.Hotel;
import com.parthiv.projects.StayAura.entity.Room;
import com.parthiv.projects.StayAura.exception.ResourceNotFoundException;
import com.parthiv.projects.StayAura.repository.HotelRepository;
import com.parthiv.projects.StayAura.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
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

        //TODO: create inventory as soon as room is created and hotel is active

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
    public void deleteRoomById(Long roomId) {
        log.info("Deleting the room with ID: {}", roomId);
        boolean exists=roomRepository.existsById(roomId);
        if(!exists) throw new ResourceNotFoundException("Room not found with ID: " + roomId);
        roomRepository.deleteById(roomId);
        //TODO: Delete all future inventory for this room
    }

    @Override
    public RoomDto updateRoomById(Long hotelId, Long roomId, RoomDto roomDto) {
        return null;
    }
}