package app;

import factory.CarFactory;
import factory.CarFactoryImpl;
import model.Carro;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o tipo do carro (FUSCA ou CIVIC): ");
        String tipo = scanner.nextLine();

        CarFactory factory = new CarFactoryImpl();
        Carro carro = factory.criarCarro(tipo);

        carro.ligar();

        scanner.close();
    }
}