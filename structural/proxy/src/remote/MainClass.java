package remote;

import java.net.ServerSocket;

// Client
public class MainClass {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(0)) { // 0 = any free port
            Thread serverThread = new Thread(() -> WeatherServer.handleOneRequest(server));
            serverThread.start();

            WeatherService service = new WeatherServiceProxy("localhost", server.getLocalPort());
            System.out.println(service.getWeather("Delhi")); // looks like a local call
            serverThread.join();
        }
    }
}
