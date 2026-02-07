package br.com.senai.s042.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;

@WebService
@SOAPBinding(style = SOAPBinding.Style.RPC)
public interface Operacoes {
    @WebMethod
     String nomeOperacao();

    @WebMethod
     String simboloOperacao();

    @WebMethod
     double calcular(double a , double b);

    @WebMethod
     void apresentarResultado(double a, double b);
}
