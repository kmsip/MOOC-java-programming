
import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(String element) {
        this.elements.add(element);
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }

    public String toString() {
        String output = "The collection " + name;

        if (elements.isEmpty()) {
            return output + " is empty.";
        }

        int count = 0;
        String element = "";
        String oneElement = "";
        for (String listElement : elements) {
            oneElement = element + listElement;
            element = element + listElement + "\n";           
            count++;
        }
        if (count == 1) {
            return output + " has " + count + " element:\n"
                    + oneElement;
        } else {
            return output + " has " + count + " elements:\n"
                    + element;
        }

    }

}
