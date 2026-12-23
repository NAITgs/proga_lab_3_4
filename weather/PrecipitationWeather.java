package weather;
import java.util.Random;

public class PrecipitationWeather extends Weather{
    @Override
    public void updateTemperature(double prev, Random rng){
        super.updateTemperature(prev, rng);

        double newTemp = getTemperature() - rng.nextDouble() * 2;
        
        setTemperature(newTemp);
        if (newTemp < -2){
            setPrecipitation(Precipitations.SNOW);
        }
        else if (newTemp >= -2 && newTemp <= 2){
            setPrecipitation(Precipitations.SLEET);
        }
        else{
            double rand = rng.nextDouble();

            if (rand < 0.05){
                setPrecipitation(Precipitations.HAIL);
            }
            else{
                setPrecipitation(Precipitations.RAIN);
            }
        }
        setWindSpeed(rng.nextDouble() * 12.0 + 3);
    }
}