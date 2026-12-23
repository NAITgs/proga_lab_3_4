package nature;
import weather.Weather;

public class ShelteredSnow extends Snow{
    private final double shelterFactor;
    
    public ShelteredSnow(double depth, double zoneAreaPercent, double shelterFactor){
        super(depth, zoneAreaPercent);
        this.shelterFactor = shelterFactor;
    }

    @Override
    public void reactToWeather(Weather w){
        applyWeather(w, 1.0 - shelterFactor * 0.8);
    }
}