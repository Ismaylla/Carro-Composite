package car;

import car.components.CarComponent;
import car.structure.CarBuilder;

public class Main {
    public static void main(String[] args) {
        CarBuilder builder = new CarBuilder();
        CarComponent carro = builder.buildCar();

        System.out.println("=== Calculando o peso total do carro ===");
        double total = carro.calculateWeight(0);
        System.out.printf("%nPeso total do carro: %.2f kg%n", total);
    }
}
