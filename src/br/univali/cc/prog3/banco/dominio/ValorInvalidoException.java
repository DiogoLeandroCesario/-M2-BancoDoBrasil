package br.univali.cc.prog3.banco.dominio;

public class ValorInvalidoException extends BancoException {
    public ValorInvalidoException() {
        super("Valor não pode ser negativo ou zero");
    }
}