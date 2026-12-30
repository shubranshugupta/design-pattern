package remote;

// Real Subject (lives on the server)
public class RealWeatherService implements WeatherService {
    @Override
    public String getWeather(String city) {
        return city + ": Sunny, 30C";
    }
}
