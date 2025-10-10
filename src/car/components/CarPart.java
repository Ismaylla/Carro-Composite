package car.components;

public class CarPart extends CarComponent {
    
    private String name;
    private double weight;

    public CarPart(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getWeight() { return weight; }

    @Override
    public double calculateWeight(double totalPartial) {
        totalPartial += weight;
        System.out.printf("Somando agora o peso de %s: %.2f. Total parcial: %.2f%n",
                          name, weight, totalPartial);
        return totalPartial;
    }
}
