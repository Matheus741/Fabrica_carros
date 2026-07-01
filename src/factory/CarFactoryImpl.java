package factory;

import model.Carro;
import model.Civic;
import model.Fusca;

public class CarFactoryImpl extends CarFactory {

    @Override
    public Carro criarCarro(String tipo) {

        if (tipo.equalsIgnoreCase("FUSCA")) {
            return new Fusca();
        } else if (tipo.equalsIgnoreCase("CIVIC")) {
            return new Civic();
        } else {
            throw new IllegalArgumentException("Tipo de carro inválido");
        }
    }
}