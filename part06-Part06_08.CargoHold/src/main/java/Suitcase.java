
import java.util.ArrayList;

public class Suitcase {

    private int maxWeight;
    private final ArrayList<Item> items;

    public Suitcase(int maxWeight) {
        this.maxWeight = maxWeight;
        this.items = new ArrayList<>();
    }

    public void addItem(Item item) {
        if (maxWeight >= item.getWeight()) {
            maxWeight -= item.getWeight();
            items.add(item);
        }
    }

    public int totalWeight() {
        int totalWeight = 0;
        for (Item item : items) {
            totalWeight += item.getWeight();
        }
        return totalWeight;
    }
    
    public Item heaviestItem(){
        if (items.isEmpty()){
            return null;
        }
        
        Item returnObject = this.items.get(0);
        
        for (Item item : items){
            if (returnObject.getWeight() < item.getWeight()){
                returnObject = item;
            }
        }
        return returnObject;
    }

    public void printItems() {
        String name = "";
        int weight = 0;
        for (Item item : items) {
            name = item.getName();
            weight = item.getWeight();
            System.out.println(name + " (" + weight + "kg)\n");
        }
    }

    @Override
    public String toString() {

        int itemCount = 0;
        for (Item item : items) {
            itemCount++;
        }

        if (itemCount == 0) {
            return itemCount + " no items " + "(" + totalWeight() + "kg)";
        }
        if (itemCount == 1) {
            return itemCount + " item " + "(" + totalWeight() + "kg)";
        } else {
            return itemCount + " items " + "(" + totalWeight() + "kg)";
        }

    }

}
