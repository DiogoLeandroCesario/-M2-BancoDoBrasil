package br.univali.cc.prog3.banco.dominio;

public class SaldoInsuficienteException extends BancoException {
    public SaldoInsuficienteException() {
        super("Saldo insuficiente para realizar a operação");
    }
}