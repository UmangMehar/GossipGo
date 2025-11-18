package com.gossipgo.chatapp.controllers;

import com.gossipgo.chatapp.entities.Message;
import com.gossipgo.chatapp.entities.Room;
import com.gossipgo.chatapp.payload.MessageRequest;
import com.gossipgo.chatapp.repositories.RoomRepository;
import com.gossipgo.chatapp.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;

@Controller
// Add CrossOrigin for REST endpoints if you are not using a global config
@CrossOrigin("http://localhost:5173")
public class ChatController {
    @Autowired
    private RoomService roomService;
    @Autowired
    private RoomRepository roomRepository;

    public ChatController(RoomService roomService) {
        this.roomService = roomService;
    }

    // for Sending and Receiving messages
    @MessageMapping("/sendMessage/{roomId}") // app/sendMessage/roomId
    @SendTo("/topic/room/{roomId}") // Corrected typo: removed the trailing ')'
    public Message sendMessage(
            @DestinationVariable String roomId,
            @RequestBody MessageRequest request
    ){
        Room room = roomService.getRoomByRoomId(request.getRoomId());

        Message message = new Message();
        message.setContent(request.getContent());
        message.setSender(request.getSender());
        message.setTimeStamp(LocalDateTime.now());

        if(room != null){
            room.getMessage().add(message);
            roomService.saveRoom(room);
        } else {
            throw new RuntimeException("Room Not Found!");
        }

        return message;
    }
}