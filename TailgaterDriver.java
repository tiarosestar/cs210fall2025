public class TailgaterDriver {
    public static void main(String[] args){
        Tailgater my_gf = new Tailgater("Raisa", true);

        System.out.println("name: " + my_gf.getName());
        System.out.println("is a Bing fan? " + my_gf.isBingFan());
        my_gf.getDrinkFromCooler();
        my_gf.getDrinkFromCooler();
        System.out.println("is cooler empty? " + Tailgater.isCoolerEmpty());
        System.out.println("number of drinks in cooler: " + Tailgater.drinksInCooler);
        System.out.println("number of tailgaters: " + Tailgater.numTailgaters);

        Tailgater my_mom = new Tailgater("Laura", true);

        Tailgater.addDrinksToCooler(2);
        System.out.println("name: " + my_mom.getName());
        System.out.println("is a Bing fan? " + my_mom.isBingFan());
        System.out.println("number of tailgaters: " + Tailgater.numTailgaters);
    }
}