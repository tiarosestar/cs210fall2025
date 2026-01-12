public class Camera {
    private double resolution;

    public Camera(double resolution){
        this.resolution = resolution;
    }

    public double getResolution(){
        return resolution;
    }

    public void setResolution(double resolution){
        if(resolution < 1.0){
            this.resolution = 1.0;
        }
        else{
            this.resolution = resolution;
        }
    }

    public String toString(){
        return "Camera: resolution = " + this.resolution;
    }
}
