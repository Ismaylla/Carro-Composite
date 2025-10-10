package car.components;

public abstract class CarComponent {
    
    public abstract String getName();
    public abstract double getWeight();

    public void add(CarComponent component) { 
        throw new UnsupportedOperationException(); 
    }

    public void remove(CarComponent component) { 
        throw new UnsupportedOperationException(); 
    }

    public CarComponent getChild(int i) { 
        throw new UnsupportedOperationException(); 
    }

    public abstract double calculateWeight(double totalPartial);
}
