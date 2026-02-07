package br.com.senai.s042.service;
import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.senai.s042.service.Operacoes")
public class Multiplicacao implements Operacoes {

    @Override
    public String nomeOperacao() {
        return "Multiplicação";
    }

    @Override
    public String simboloOperacao() {
        return "*";
    }

    @Override
    public double calcular(double a, double b) {
        return a * b;
    }

    @Override
    public void apresentarResultado(double a,double b ) {
        System.out.println("O RESULTADO," + nomeOperacao() + " ( " + a + simboloOperacao() + " " + b + " ) É " + calcular(a,b) + ".");
    }
}
