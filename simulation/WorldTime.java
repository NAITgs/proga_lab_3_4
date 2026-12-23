package simulation;
class WorldTime{
    private int day;

    public WorldTime(){
        day = 0;
    }
    
    public void nextDay(){
        day++;
    }

    public int getDay(){
        return day;
    }

    @Override
    public String toString(){
        return String.format(
            "Day %d",
            day
        );
    }
}