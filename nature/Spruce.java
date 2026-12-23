package nature;
import java.util.UUID;
class Spruce{
    private double height;
    private double crownRadius;
    private double crownDensity;
    private double crownArea;
    private final UUID id;

    public Spruce(double height, double crownRadius, double crownDensity){
        this.height = height;
        this.crownRadius = crownRadius;
        this.crownDensity = crownDensity;
        id = UUID.randomUUID();
        calculateArea();
    }
    
    private void calculateArea(){
        double effectiveDensity = 1 - Math.exp(-0.5 * crownDensity * height);
        crownArea = Math.PI * ( Math.pow(crownRadius, 2) ) * effectiveDensity;
    }

    public double getArea(){
        return crownArea;
    }

    @Override 
    public boolean equals(Object other){
        if (other instanceof Spruce){
            Spruce spr = (Spruce) other;
            return spr.id.equals(id);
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
        return String.format(
            "Spruce[height=%.2f, crownRadius=%.2f, crownDensity=%.2f, crownArea=%.2f]",
            height,
            crownRadius,
            crownDensity,
            crownArea
        );
    }
}