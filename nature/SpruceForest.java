package nature;
import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;

public class SpruceForest{
    private ArrayList<Spruce> spruces;
    private double coverageArea;
    private double allArea;
    private final UUID id;

    public SpruceForest(int sprucesCount, Random rng, double allArea){
        this.spruces = new ArrayList<>(sprucesCount);
        this.allArea = allArea;
        id = UUID.randomUUID();
        generateForest(sprucesCount, rng);
        calculateCoverageArea();
    }

    private void generateForest(int sprucesCount, Random rng){
        for (int i = 0; i < sprucesCount; i++){
            spruces.add(generateSpruce(rng));
        }
    }

    private Spruce generateSpruce(Random rng){
        double height = 1.0 + 24.0 * rng.nextDouble();
        double crownRadius = height * (0.15 + 0.1 * rng.nextDouble());
        double crownDensity = 0.1 + 0.9 * rng.nextDouble();

        return new Spruce(height, crownRadius, crownDensity);
    }

    private void calculateCoverageArea(){
        coverageArea = 0;
        for(Spruce spruce: spruces){
            double freeRatio = 1.0 - (coverageArea/allArea);
            coverageArea = Math.min(allArea, coverageArea + spruce.getArea() * freeRatio);
        }
    }

    public double getCoverageArea(){
        return coverageArea;
    }

    public int getSprucesCount(){
        return spruces.size();
    }

    public ForestShelter estimateShelter(){
        double shelteredAreaPercent = (coverageArea / allArea) * 100.0;
        double shelterFactor = coverageArea / allArea;

        return new ForestShelter(shelteredAreaPercent, shelterFactor);
    }

    @Override
    public String toString(){
        return String.format(
            "SpruceForest[trees=%d, coverageArea=%.2f / %.2f (%.1f%%)]",
            spruces.size(),
            coverageArea,
            allArea,
            (coverageArea / allArea) * 100.0
        );
    }

    @Override
    public boolean equals(Object other){
        if (other instanceof SpruceForest){
            SpruceForest forest1 = (SpruceForest)other;
            return forest1.id.equals(id);
        }
        else{
            return false;
        }
    }

    @Override
    public int hashCode(){
        return id.hashCode();
    }
}