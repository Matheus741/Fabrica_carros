package factory;

import model.Carro;

public abstract class CarFactory {

    public abstract Carro criarCarro(String tipo);
}