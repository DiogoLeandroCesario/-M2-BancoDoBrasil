package br.univali.cc.prog3.banco.dominio;

public class NumeroContaDuplicadoException extends BancoException {
    public NumeroContaDuplicadoException(int numero) {
        super("Já existe uma conta com o número " + numero);
    }
}