public class SmartSpeaker extends SmartDevice {
    int volume;
   
    public SmartSpeaker(String name, boolean status){
        super(name, status);
        volume = 24;
    }

    public void turnOn(){
        setStatus(true);
        System.out.println(getName() + " is now ON. Playing music...");
    }

    public void turnOff(){
        setStatus(false);
        System.out.println(getName() + " is now OFF.");
    }

    public void adjustSettings(int volume){
        this.volume = volume;
        System.out.println(getName() + " volume set to " + volume + "%.");
    }
}