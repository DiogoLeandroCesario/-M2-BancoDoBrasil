package br.univali.cc.prog3.banco.dominio;

public class ContaInexistenteException extends BancoException {
    public ContaInexistenteException(int numero) {
        super("Conta " + numero + " não existe");
    }
}