package in.mindcraft.WebSocketConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import in.mindcraft.handler.MyWebSocketHandler;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

   @Autowired
	private  MyWebSocketHandler mywebSocketHandler;
   
 public WebSocketConfig(MyWebSocketHandler mywebSocketHandler) {
	super();
	this.mywebSocketHandler = mywebSocketHandler;
}




	@Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(mywebSocketHandler, "/data1")
                .setAllowedOrigins("*");
    }
}

