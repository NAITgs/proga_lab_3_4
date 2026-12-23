class Spruce{
    private double height;
    private double crownRadius;
    private double crownDensity;
    private double crownArea;

    public Spruce(double height, double crownRadius, double crownDensity){
        this.height = height;
        this.crownRadius = crownRadius;
        this.crownDensity = crownDensity;
        calculateArea();
    }
    
    private void calculateArea(){
        double effectiveDensity = 1 - Math.exp(-0.5 * crownDensity * height);
        crownArea = Math.PI * ( Math.pow(crownRadius, 2) ) * effectiveDensity;
    }

    public double getArea(){
        return crownArea;
    }
}