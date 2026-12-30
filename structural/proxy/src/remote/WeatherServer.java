package remote;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.net.ServerSocket;
import java.net.Socket;

// Server: receives a request and calls the real object
public class WeatherServer {
    static void handleOneRequest(ServerSocket server) {
        try (Socket socket = server.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            out.println(new RealWeatherService().getWeather(in.readLine()));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
