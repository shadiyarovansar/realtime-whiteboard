package com.shadiyarov.whiteboard.websocket;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class EchoWebSocketHandler extends TextWebSocketHandler {

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String received = message.getPayload();
        System.out.println("Received message: " + received);

        String response = "Echo: " + received;
        session.sendMessage(new TextMessage(response));
    }
}
