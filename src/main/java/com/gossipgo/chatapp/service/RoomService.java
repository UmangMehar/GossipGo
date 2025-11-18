package com.gossipgo.chatapp.service;

import com.gossipgo.chatapp.entities.Room;
import org.springframework.stereotype.Service;

@Service
public interface RoomService {
    Room getRoomByRoomId(String roomId);
    Room saveRoom(Room room);
}
