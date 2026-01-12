public class SmartHome {
    public static void main(String[] args){
        SmartDevice[] tech = new SmartDevice[2];

        tech[0] = new SmartThermostat("Bedroom Thermostat", false);
        tech[1] = new SmartSpeaker("Kitchen Speaker", false);

        for(int i = 0; i < tech.length; i++){
            tech[i].displayStatus();
            tech[i].turnOn();
            if(tech[i] instanceof SmartThermostat){
                tech[i].adjustSettings(68);
            }
            if(tech[i] instanceof SmartSpeaker){
                tech[i].adjustSettings(100);
            }
            tech[i].turnOff();
            System.out.println();
        }       

    }
}