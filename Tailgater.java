public class Tailgater {
    public static int drinksInCooler = 10;
    public static int numTailgaters = 0;
    private String name;
    private boolean isBingFan;
    private int drinks;

    public Tailgater(String name, boolean isBingFan){
        this.name = name;
        this.isBingFan = isBingFan;
        if(!(isBingFan)){
            for(int i = 0; i < 20; i++){
                System.out.println("Go Binghamton!!!!!");
            }
        }
        drinks = 0;
        numTailgaters++;
    }

    public String getName(){
        return this.name;
    }

    public boolean isBingFan(){
        return this.isBingFan;
    }

    public void getDrinkFromCooler(){
        if(!(isCoolerEmpty())){
            drinksInCooler -= 1;
            drinks++;
        }
        else{
            System.out.println("The cooler is empty");
        }
    }

    public static boolean isCoolerEmpty(){
        if(drinksInCooler == 0){
            return true;
        }
        else{
            return false;
        }
    }

    public static void addDrinksToCooler(int drinks){
        drinksInCooler += drinks;
        System.out.println("There are " + drinksInCooler + " drinks in the cooler");
    }

}