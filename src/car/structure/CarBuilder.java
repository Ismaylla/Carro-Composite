package car.structure;

import car.components.*;

public class CarBuilder {

    public CarComponent buildCar() {
        
        // Partes simples da carroceria
        CarPart paraLamas = new CarPart("Para-lamas", 15);
        CarPart portas = new CarPart("Portas", 40);
        CarPart paineis = new CarPart("Painéis", 25);
        CarPart portaMalas = new CarPart("Porta-malas", 20);
        CarPart capo = new CarPart("Capô", 18);

        // Partes do trem de força e chassi
        CarPart motor = new CarPart("Motor", 120);
        CarPart transmissao = new CarPart("Transmissão", 50);
        CarPart diferencial = new CarPart("Diferencial", 35);
        CarPart rodas = new CarPart("Rodas", 80);
        CarPart suspensao = new CarPart("Suspensão", 60);

        // Trem de força
        CarComposite tremDeForca = new CarComposite("Trem de Força");
        tremDeForca.add(motor);
        tremDeForca.add(transmissao);
        tremDeForca.add(diferencial);
        tremDeForca.add(rodas);

        // Chassi
        CarComposite chassi = new CarComposite("Chassi");
        chassi.add(tremDeForca);
        chassi.add(suspensao);

        // Carroceria
        CarComposite carroceria = new CarComposite("Carroceria");
        carroceria.add(paraLamas);
        carroceria.add(portas);
        carroceria.add(paineis);
        carroceria.add(portaMalas);
        carroceria.add(capo);

        // Carro completo
        CarComposite carro = new CarComposite("Carro");
        carro.add(carroceria);
        carro.add(chassi);

        return carro;
    }
}
