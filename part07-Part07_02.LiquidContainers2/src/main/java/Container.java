
import java.util.ArrayList;

public class Container {

    private int liquid;

    public Container() {
        this.liquid = 0;
    }

    public int contains() {
        return liquid;
    }

    public void add(int amount) {
        if (this.contains() + amount < 100 && amount > 0) {
            liquid += amount;
        } else {
            liquid = 100;
        }
    }

    public void remove(int amount) {
        if (this.contains() - amount > 0) {
            liquid -= amount;
        } else {
            liquid = 0;
        }
    }

    @Override
    public String toString() {
        return this.contains() + "/100";
    }

}
