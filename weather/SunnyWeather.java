package weather;
import java.util.Random;

public class SunnyWeather extends Weather{
    @Override
    public void updateTemperature(double prev, Random rng){
        super.updateTemperature(prev, rng);

        double newTemp = getTemperature() + rng.nextDouble() * 2;
        
        setTemperature(newTemp);
        setPrecipitation(Precipitations.NONE);
        setWindSpeed(rng.nextDouble() * 5.0);
    }
}