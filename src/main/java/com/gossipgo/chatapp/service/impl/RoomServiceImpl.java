package com.gossipgo.chatapp.service.impl;


import com.gossipgo.chatapp.entities.Room;
import com.gossipgo.chatapp.repositories.RoomRepository;
import com.gossipgo.chatapp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoomServiceImpl implements RoomService {
    @Autowired
    private RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room getRoomByRoomId(String roomId) {
        return roomRepository.findByRoomId(roomId);
    }

    public Room saveRoom(Room room) {
        return roomRepository.save(room);  // repository save method
    }
}
