package nature;
import java.util.UUID;

import weather.Weather;
import weather.WeatherReactive;

abstract class WaterSubstance implements WeatherReactive{
    private final UUID id = UUID.randomUUID();
    
    @Override
    public boolean equals(Object other){
        if (other instanceof WaterSubstance){
            WaterSubstance ws = (WaterSubstance) other;
            return ws.id.equals(id);
        }
        else{
            return false;
        }
    }

    @Override
    public abstract void reactToWeather(Weather weather);

    @Override
    public int hashCode(){
        return id.hashCode();
    }
}