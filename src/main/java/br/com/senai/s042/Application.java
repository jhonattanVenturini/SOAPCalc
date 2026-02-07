package br.com.senai.s042;

import br.com.senai.s042.service.Divisão;
import br.com.senai.s042.service.Multiplicacao;
import br.com.senai.s042.service.Soma;
import br.com.senai.s042.service.Subtracao;
import jakarta.xml.ws.Endpoint;

public class Application {
    public static void main(String[] args) {
        System.out.println("Publicando web services...");

        Endpoint.publish("http://Localhost:8080/calculadora/soma" , new Soma());
        Endpoint.publish("http://Localhost:8080/calculadora/divisao", new Divisão());
        Endpoint.publish("http://Localhost:8080/calculadora/subtracao", new Subtracao());
        Endpoint.publish("http://Localhost:8080/calculadora/multiplicacao" , new Multiplicacao());

        System.out.println("Webservice publicado com sucesso!");
    }
}
