package weather;
import java.util.Random;

public class CloudyWeather extends Weather{
    @Override
    public void updateTemperature(double prev, Random rng){
        super.updateTemperature(prev, rng);

        double newTemp = getTemperature() + rng.nextDouble() * 2 - 1;
        
        setTemperature(newTemp);
        setPrecipitation(Precipitations.NONE);
        setWindSpeed(rng.nextDouble() * 8.0 + 2);
    }
}