package weather;
import java.util.Random;
import java.util.UUID;

public abstract class Weather{
    private final double criticalTemperature = 20.0;
    private double windSpeed;
    private double temperature;
    private Precipitations precipitationType;
    private final UUID id = UUID.randomUUID();

    public double getWindSpeed(){
        return windSpeed;
    }

    public double getTemperature(){
        return temperature;
    }

    public Precipitations getPrecipitationType(){
        return precipitationType;
    }

    public void updateTemperature(double prev, Random rng){
        double newTemp = prev + (rng.nextDouble() - (prev / criticalTemperature) - 0.1) * (rng.nextDouble() * 4);
        setTemperature(newTemp);
    }

    protected void setTemperature(double value){
        if (value > 0){
            temperature = Math.min(value, criticalTemperature + 5);
        }
        else{
            temperature = Math.max(value, -criticalTemperature - 5);
        }
    }

    protected void setPrecipitation(Precipitations p){
        precipitationType = p;
    }

    protected void setWindSpeed(double windS){
        windSpeed = Math.min(Math.max(0, windS), 30);
    }

    @Override
    public boolean equals(Object other){
        if (other instanceof Weather){
            Weather w = (Weather)other;
            return w.id.equals(id);
        }
        else{
            return false;
        }
    }

    @Override
    public int hashCode(){
        return id.hashCode();
    }

    @Override 
    public String toString(){
        return getClass().getSimpleName() + String.format(
            "[windSpeed=%.2f, temperature=%.2f, precipitationType=%s]",
            windSpeed,
            temperature,
            precipitationType
        );
    }
}