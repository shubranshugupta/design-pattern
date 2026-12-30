package remote;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.net.Socket;

// Proxy (lives on the client)
public class WeatherServiceProxy implements WeatherService {
    private final String host;
    private final int port;

    WeatherServiceProxy(String host, int port) {
        this.host = host;
        this.port = port;
    }

    @Override
    public String getWeather(String city) {
        try (Socket socket = new Socket(host, port);
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            out.println(city);    // send the request
            return in.readLine(); // read the reply
        } catch (IOException e) {
            throw new UncheckedIOException("Weather server is not reachable", e);
        }
    }
}
