package car.components;

import java.util.ArrayList;
import java.util.List;

public class CarComposite extends CarComponent {
    private String name;
    private List<CarComponent> children = new ArrayList<>();

    public CarComposite(String name) {
        this.name = name;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getWeight() { return 0; } // compostos não têm peso próprio

    @Override
    public void add(CarComponent component) {
        children.add(component);
    }

    @Override
    public void remove(CarComponent component) {
        children.remove(component);
    }

    @Override
    public CarComponent getChild(int i) {
        return children.get(i);
    }

    @Override
    public double calculateWeight(double totalPartial) {
        System.out.println("\nCalculando peso de: " + name);
        for (CarComponent component : children) {
            totalPartial = component.calculateWeight(totalPartial);
        }
        return totalPartial;
    }
}
