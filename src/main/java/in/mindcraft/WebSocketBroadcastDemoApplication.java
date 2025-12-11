package in.mindcraft;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.socket.WebSocketHandler;

import in.mindcraft.handler.MyWebSocketHandler;

@SpringBootApplication
@EnableScheduling
public class WebSocketBroadcastDemoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(WebSocketBroadcastDemoApplication.class, args);
	}

	@Autowired
	private MyWebSocketHandler mywebsocketHandler; 
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		startBroadCasting();
	}

	private void startBroadCasting() {
		
		new Thread(()->{
			try {
			while(true) {
				mywebsocketHandler.broadMessages();
				Thread.sleep(3000);
			}
		} catch(InterruptedException e) {
			}
		}).start();
	}
}
