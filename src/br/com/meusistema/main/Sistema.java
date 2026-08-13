package br.com.meusistema.main;

import br.com.meusistema.model.Carro;

public class Sistema {
    public static void main(String[] args) {
        System.out.println("Iniciando o sistema...");

        Carro carro = new Carro();

        carro.setModelo("Fusca");
        carro.setCor("Azul");
        carro.setVelocidade(-500);
        carro.buzinar();

        Carro carro2 = new Carro();
        carro2.setModelo("Gol");
        carro2.setCor("Vermelho");

        carro2.buzinar();
    }
}
