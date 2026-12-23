package simulation;
import java.util.Random;

import exceptions.InvalidSimulationParametersException;
import nature.ForestShelter;
import nature.Lake;
import nature.OpenSnow;
import nature.ShelteredSnow;
import nature.SpruceForest;
import weather.CloudyWeather;
import weather.PrecipitationWeather;
import weather.SunnyWeather;
import weather.Weather;

public class SimulationController{
    private final int days;
    private final Random rng;
    private final WorldTime time;
    private final SpruceForest forest;
    private final Lake lake;
    private final OpenSnow openSnow;
    private final ShelteredSnow shelteredSnow;
    
    private double temperature;
    private Weather currentWeather;

    public SimulationController(int days, int sprucesCount, int allArea, double temperature, double startIceThickness, double depthOpenSnow, double depthShelteredSnow) throws InvalidSimulationParametersException{
        if (days <= 0){
            throw new InvalidSimulationParametersException("Продолжительность симуляции не может быть <= 0");
        }
        else if (sprucesCount < 0){
            throw new InvalidSimulationParametersException("Количество елей не может быть < 0");
        }
        else if (temperature < -25 || temperature > 25 || ! Double.isFinite(temperature)){
            throw new InvalidSimulationParametersException("Температура должна находиться в диапазоне от -25 до +25 и быть конечным числом");
        }
        else if (allArea <= 0){
            throw new InvalidSimulationParametersException("Общая площадь территории должна быть > 0");
        }
        else if (startIceThickness < 0 || ! Double.isFinite(startIceThickness)){
            throw new InvalidSimulationParametersException("Толщина льда должна быть >= 0 и являться конечным числом");
        }
        else if (depthOpenSnow < 0 || ! Double.isFinite(depthOpenSnow)){
            throw new InvalidSimulationParametersException("Глубина снега должна быть >= 0 и являться конечным числом");
        }
        else if (depthShelteredSnow < 0 || ! Double.isFinite(depthShelteredSnow)){
            throw new InvalidSimulationParametersException("Глубина снега должна быть >= 0 и являться конечным числом");
        }

        this.days = days;
        this.temperature = temperature;

        time = new WorldTime();
        rng = new Random();
        forest = new SpruceForest(sprucesCount, rng, allArea);
        
        ForestShelter fs = forest.estimateShelter();
        
        lake = new Lake(startIceThickness);
        openSnow = new OpenSnow(depthOpenSnow, 100 - fs.shelteredAreaPercent());
        shelteredSnow = new ShelteredSnow(depthShelteredSnow, fs.shelteredAreaPercent(), fs.shelterFactor());
    }

    private Weather generateWeather(){
        double randValue = rng.nextDouble();
        Weather weather;

        if (randValue <= 0.3){
            weather = new SunnyWeather();
        }
        else if(randValue <= 0.7){
            weather = new CloudyWeather();
        }
        else{
            weather = new PrecipitationWeather();
        }

        weather.updateTemperature(temperature, rng);

        return weather;
    }

    private void simulateDay(){
        time.nextDay();
        currentWeather = generateWeather();
        temperature = currentWeather.getTemperature();
        lake.reactToWeather(currentWeather);
        openSnow.reactToWeather(currentWeather);
        shelteredSnow.reactToWeather(currentWeather);
        printState();
    }

    private String precipitationsName(){
        switch (currentWeather.getPrecipitationType()){
            case NONE:
                return "нет";
            case RAIN:
                return "дождь";
            case SLEET:
                return "мокрый снег";
            case HAIL:
                return "град";
            case SNOW:
                return "снег";
            default:
                return "нет";
        }
    }

    private void printState(){
        System.out.printf("-----------------------------------------\n==> Номер дня: %4d \n-----------------------------------------\n", time.getDay());
        System.out.printf("- Текущая температура: %.2f°C\n", temperature);
        
        if (currentWeather != null){
            System.out.printf("- Текущая скорость ветра: %.2f м/с\n", currentWeather.getWindSpeed());
            System.out.printf("- Осадки: %s\n", precipitationsName());
        }

        System.out.println("-----------------------------------------\n> Состояние озера\n-----------------------------------------");
        System.out.printf("- Толщина льда: %.2f см\n", lake.getIceThickness());
        System.out.printf("- Доля открытой воды: %.2f%%\n", lake.getShoreWaterRatio() * 100);

        System.out.println("-----------------------------------------\n> Состояние снега на открытой местности\n-----------------------------------------");
        System.out.printf("- Глубина: %.2f см\n", openSnow.getDepth());
        System.out.printf("- Процент покрытия: %.2f%%\n", openSnow.getCoveragePercent());

        System.out.println("-----------------------------------------\n> Состояние снега под елями\n-----------------------------------------");
        System.out.printf("- Глубина: %.2f см\n", shelteredSnow.getDepth());
        System.out.printf("- Процент покрытия: %.2f%%\n", shelteredSnow.getCoveragePercent());
        System.out.println("-----------------------------------------\n\n\n");
    }

    public void run(){
        System.out.println("-----------------------------------------\n>> СТАРТ СИМУЛЯЦИИ <<\n-----------------------------------------\n");
        System.out.println("-----------------------------------------\n> Заданный лес\n-----------------------------------------");
        System.out.printf("- Количество елей: %d\n", forest.getSprucesCount());
        System.out.printf("- Покрытая площадь: %.2f м^2\n", forest.getCoverageArea());
        System.out.println("-----------------------------------------\n\n");

        printState();
        for (int i = 0; i < days; i++){
            simulateDay();
        }
    }
}