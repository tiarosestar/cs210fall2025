/**
 * Driver class for testing both ArrayBasedList and LinkedBasedList implementations.
 */
public class Driver {

    public static void main(String[] args) {
        System.out.println("===== Testing ArrayBasedList =====");
        ListADT arrayList = new ArrayBasedList(5);
        performListOperations(arrayList);

        System.out.println("\n===== Testing LinkedBasedList =====");
        ListADT linkedList = new LinkedBasedList();
        performListOperations(linkedList);
    }

    /**
     * Performs a series of tests on the provided list implementation.
     */
    public static void performListOperations(ListADT list) {
        System.out.println("--- Adding elements ---");
        list.add(0, "Milk");
        list.add(1, "Cheese");
        list.add(2, "Bread");
        list.add(3, "Beef");
        list.add(2, "Apples");//Requires elements shifting
        list.add(4, "Yogurt");
        list.add(5, "Pepper");
        list.add(6, "Pineapple"); //ArrayBasedList implementation will perform automatic resizing.
        System.out.println("List contents: " + list.print(", "));
        System.out.println("Size: " + list.size());

        System.out.println("\n--- Removing elements ---");
        System.out.println("Removed element at index 1: " + list.remove(1)); // remove Cheese
        System.out.println("List after removal: " + list.print(", "));
        System.out.println("Removed element at invalid index 10: " + list.remove(10)); // invalid index
        System.out.println("List after invalid removal: " + list.print(", "));
        System.out.println("Size: " + list.size());

        System.out.println("\n--- Accessing elements ---");
        try {
            System.out.println("Element at index 2: " + list.getIndex(2));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.println("Element at invalid index -1: " + list.getIndex(-1));
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- Searching and checking ---");
        System.out.println("List contains 'Bread'? " + list.contains("Bread"));
        System.out.println("List contains 'Chicken'? " + list.contains("Chicken"));
        System.out.println("Index of 'Bread': " + list.indexOf("Bread"));
        System.out.println("Index of 'Milk': " + list.indexOf("Milk"));
        System.out.println("Index of 'Fish': " + list.indexOf("Fish"));

        System.out.println("\n--- Updating elements ---");
        System.out.println("Set index 1 to 'Butter': " + list.set(1, "Butter"));
        System.out.println("List after set: " + list.print(", "));
        System.out.println("Attempt to set invalid index 10: " + list.set(10, "Eggs"));
        System.out.println("List after invalid set: " + list.print(", "));

        System.out.println("\n--- Reversing list ---");
        System.out.println("Before reverse: " + list.print(", "));
        list.reverse();
        System.out.println("After reverse: " + list.print(", "));

        System.out.println("\n--- Clearing list ---");
        list.clear();
        System.out.println("List after clear: " + list.print(", "));
        System.out.println("Size after clear: " + list.size());

        System.out.println("\n--- Boundary testing ---");
        System.out.println("Add at index 0: " + list.add(0, "Yogurt"));
        System.out.println("Add at index beyond size: " + list.add(3, "Juice"));
        System.out.println("Current list: " + list.print(", "));
        System.out.println("Remove at index 0: " + list.remove(0));
        System.out.println("Remove at invalid index: " + list.remove(5));
        System.out.println("Final list: " + list.print(", "));
        System.out.println("****************************************");
    }
}
