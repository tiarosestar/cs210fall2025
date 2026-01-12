public class Drone {
    private double maxHeight;

    public Drone(double maxHeight){
        this.maxHeight = maxHeight;
    }

    public double getMaxHeight(){
        return maxHeight;
    }

    public void setMaxHeight(double maxHeight){
        if(maxHeight < 0.0){
            this.maxHeight = 0.0;
        }
        else{
            this.maxHeight = maxHeight;
        }
    }

    public String toString(){
        return "Drone: maxHeight = " + this.maxHeight;
    }
}
