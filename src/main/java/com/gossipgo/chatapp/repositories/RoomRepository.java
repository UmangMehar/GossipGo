package com.gossipgo.chatapp.repositories;

import com.gossipgo.chatapp.entities.Room;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends MongoRepository<Room,String> {

    // get room using room id
    Room findByRoomId(String roomId);
}
