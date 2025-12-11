package in.mindcraft.handler;

import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.ArrayList;

@Component
public class MyWebSocketHandler extends TextWebSocketHandler {

    private final List<WebSocketSession> sessions = new ArrayList<>();
    private int counter = 1;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.add(session);
        System.out.println("WebSocket Connection Established: " + session.getId());
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        System.out.println("Received from client: " + message.getPayload());

        // --- ADD SERVER RESPONSE HERE ---
        String clientMsg = message.getPayload().trim();

        String acknowledgment;

        // Example condition (you can modify)
        if (clientMsg.equalsIgnoreCase("Hi Server")) {
            acknowledgment = "Hi Akshay, I received your message!";
        } else {
            acknowledgment = "Server received: " + clientMsg;
        }

        try {
            // Send acknowledgment back to client
            session.sendMessage(new TextMessage(acknowledgment));
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Optionally broadcast to all other clients
        // broadcastMessage("Broadcast: " + clientMsg);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.remove(session);
        System.out.println("WebSocket connection closed: " + session.getId());
    }

    // Existing method
    public void broadMessages() {
        String message = "Hi from Akshay " + counter++;
        for (WebSocketSession session : sessions) {
            try {
                session.sendMessage(new TextMessage(message));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Optional Broadcast helper
    private void broadcastMessage(String msg) {
        for (WebSocketSession session : sessions) {
            try {
                session.sendMessage(new TextMessage(msg));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
