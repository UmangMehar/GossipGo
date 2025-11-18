package com.gossipgo.chatapp.controllers;

import com.gossipgo.chatapp.entities.Message;
import com.gossipgo.chatapp.entities.Room;
import com.gossipgo.chatapp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/rooms")
@CrossOrigin("http://localhost:3000")
public class RoomController{

    @Autowired
    private RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    // create room
    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody String roomId){
        if(roomService.getRoomByRoomId(roomId) != null){
            // Room already exists
            return ResponseEntity.badRequest().body("Room already exists");
        }
        // create new room
        Room room = new Room();
        room.setRoomId(roomId);
        Room SavedRoom =  roomService.saveRoom(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(SavedRoom);
    }


    // get room means Try to join room
    @GetMapping("/{roomId}")
    public ResponseEntity<?> joinRoom(@PathVariable String roomId){
        roomId = roomId.trim();

        Room room = roomService.getRoomByRoomId(roomId);
        if(room == null){
            return ResponseEntity.badRequest().body("Room Not Found");
        }

        return ResponseEntity.ok(room);
    }

    // get Message of the room
    @GetMapping("{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(
            @PathVariable String roomId,
            @RequestParam(value = "page",defaultValue = "0",required = false) int page,
            @RequestParam(value = "size",defaultValue = "20",required = false) int size
    ){
        roomId = roomId.trim();
        Room room = roomService.getRoomByRoomId(roomId);

        if(room == null){
            return ResponseEntity.badRequest().build();
        }
        List<Message> messages = room.getMessage();
        int start = Math.max(0,messages.size() - (page + 1) * size);
        int end = Math.min(start + size, messages.size());
        List<Message> paginationMessages = messages.subList(start,end);
        return ResponseEntity.ok(paginationMessages);
    }
}
