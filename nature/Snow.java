package nature;
import weather.Precipitations;
import weather.Weather;

abstract class Snow extends WaterSubstance{
    private double depth;
    private double coveragePercent;
    private final double zoneAreaPercent;

    protected Snow(double depth, double zoneAreaPercent){
        this.depth = depth;
        this.zoneAreaPercent = zoneAreaPercent;
        coveragePercent = 100;
    }

    protected void applyWeather(Weather w, double meltMultiplier){
        double currentTemperature = w.getTemperature();
        if (currentTemperature > 0){
            setDepth(depth - currentTemperature * 0.5 * meltMultiplier);
            if (depth < 10 && depth != 0){
                setCoveragePercent(coveragePercent - currentTemperature * (0.8 / depth) * meltMultiplier);
            }
        }

        if (w.getPrecipitationType() == Precipitations.SNOW){
            setDepth(depth + 4);
            setCoveragePercent(coveragePercent + 70);
        }
        else if (w.getPrecipitationType() == Precipitations.SLEET){
            setDepth(depth + 2);
            setCoveragePercent(coveragePercent + 40);
        }
        else if (w.getPrecipitationType() == Precipitations.HAIL){
            setDepth(depth + 0.5);
            setCoveragePercent(coveragePercent + 10);
        }

        if (depth == 0){
            coveragePercent = 0;
        }
        else if (depth >= 10){
            coveragePercent = 100;
        }
    }

    private void setDepth(double newDepth){
        depth = Math.max(newDepth, 0);
    }

    private void setCoveragePercent(double newValue){
        coveragePercent = Math.min( Math.max(newValue, 0), 100 );
    }

    public double getDepth(){
        return depth;
    }

    public double getCoveragePercent(){
        return coveragePercent;
    }

    public double getZoneAreaPercent(){
        return zoneAreaPercent;
    }

    @Override
    public String toString(){
        return String.format(
            "Snow[depth=%.2f cm, coverage=%.1f%%, zoneArea=%.1f%%]",
            depth,
            coveragePercent,
            zoneAreaPercent
        );
    }
}