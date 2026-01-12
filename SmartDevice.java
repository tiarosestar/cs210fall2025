public abstract class SmartDevice {
    private String name;
    private boolean status;

    public SmartDevice(String name, boolean status){
        this.name = name;
        this.status = false;
    }

    public abstract void turnOn();
    
    public abstract void turnOff();

    public abstract void adjustSettings(int value);

    public void displayStatus(){
        if(status){
            System.out.println(name + " is ON");
        }
        else{
            System.out.println(name + " is OFF");
        }
    }

    public String getName(){
        return name;
    }

    public void setStatus(boolean status){
        this.status = status;
    }
}