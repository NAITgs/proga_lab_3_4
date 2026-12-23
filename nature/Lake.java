package nature;
import weather.Weather;

public class Lake extends WaterSubstance{
    private double iceThickness;
    private double shoreWaterRatio;

    public Lake(double startIceThickness){
        iceThickness = startIceThickness;
        shoreWaterRatio = 0;
    }

    @Override
    public void reactToWeather(Weather weather){
        double currentTemperature = weather.getTemperature();
        if (currentTemperature > 0){
            setIceThickness(iceThickness - currentTemperature * 0.3);
            setShoreWaterRatio(shoreWaterRatio + currentTemperature * 0.005);
        }
        else{
            setIceThickness(iceThickness - currentTemperature * 0.1);
            setShoreWaterRatio(shoreWaterRatio + currentTemperature * 0.002);
        }

        if (iceThickness == 0){
            setShoreWaterRatio(1);
        }
    }

    private void setIceThickness(double Thickness){
        iceThickness = Math.max(Thickness, 0);
    }

    private void setShoreWaterRatio(double Ratio){
        shoreWaterRatio = Math.min(Math.max(Ratio, 0), 1.0);
    }

    public double getIceThickness(){
        return iceThickness;
    }

    public double getShoreWaterRatio(){
        return shoreWaterRatio;
    }

    @Override
    public String toString(){
        return String.format(
            "Lake[iceThickness=%.2f cm, openWater=%.1f%%]",
            iceThickness,
            shoreWaterRatio * 100
        );
    }
}