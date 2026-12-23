package nature;
import weather.Weather;

public class OpenSnow extends Snow{
    public OpenSnow(double depth, double zoneAreaPercent){
        super(depth, zoneAreaPercent);
    }

    @Override
    public void reactToWeather(Weather weather){
        applyWeather(weather, 1.0);
    }
}