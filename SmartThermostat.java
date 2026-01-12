public class SmartThermostat extends SmartDevice {
    int temp;

    public SmartThermostat(String name, boolean status){
        super(name, status);
        temp = 72;
    }

    public void turnOn(){
        setStatus(true);
        System.out.println(getName() + " is now ON. Temperature set to " + temp + "°F.");
    }

    public void turnOff(){
        setStatus(false);
        System.out.println(getName() + " is now OFF.");
    }
    
    public void adjustSettings(int temp){
        this.temp = temp;
        System.out.println(getName() + " adjusted to " + temp + "°F.");
    }
}