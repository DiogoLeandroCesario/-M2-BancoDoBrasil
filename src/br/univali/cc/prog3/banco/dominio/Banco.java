package br.univali.cc.prog3.banco.dominio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Banco {
    private String nome;
    private int numero;
    private Map<Integer, ContaCorrente> contas; // Usando Map em vez de array

    public Banco(String nome, int numero) {
        this.nome = nome;
        this.numero = numero;
        this.contas = new HashMap<>();
    }

    // Método para o Caixa definir o número da conta
    public void criarConta(int numeroConta, double saldoInicial) throws NumeroContaDuplicadoException, ValorInvalidoException {
        if (contas.containsKey(numeroConta)) {
            throw new NumeroContaDuplicadoException(numeroConta);
        }
        if (saldoInicial < 0) {
            throw new ValorInvalidoException();
        }
        this.contas.put(numeroConta, new ContaCorrente(numeroConta, saldoInicial));
    }

    // Método para o Caixa definir o número da conta com limite
    public void criarConta(int numeroConta, double saldoInicial, double limite) throws NumeroContaDuplicadoException, ValorInvalidoException {
        if (contas.containsKey(numeroConta)) {
            throw new NumeroContaDuplicadoException(numeroConta);
        }
        if (saldoInicial < 0 || limite < 0) {
            throw new ValorInvalidoException();
        }
        this.contas.put(numeroConta, new ContaCorrente(numeroConta, saldoInicial, limite));
    }

    private ContaCorrente localizarConta(int numero) throws ContaInexistenteException {
        ContaCorrente conta = contas.get(numero);
        if (conta == null) {
            throw new ContaInexistenteException(numero);
        }
        return conta;
    }

    public void depositar(int numero, double valor) throws ContaInexistenteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException();
        }
        ContaCorrente contaCorrente = this.localizarConta(numero);
        contaCorrente.depositar(valor);
    }

    public void sacar(int numero, double valor) throws ContaInexistenteException, SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException();
        }
        ContaCorrente contaCorrente = this.localizarConta(numero);
        if (!contaCorrente.sacar(valor)) {
            throw new SaldoInsuficienteException();
        }
    }

    public void transferir(int numeroOrigem, int numeroDestino, double valor)
            throws ContaInexistenteException, SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException();
        }
        ContaCorrente origem = this.localizarConta(numeroOrigem);
        ContaCorrente destino = this.localizarConta(numeroDestino);

        if (!origem.sacar(valor)) {
            throw new SaldoInsuficienteException();
        }
        destino.depositar(valor);
    }

    public String emitirExtrato(int numero) throws ContaInexistenteException {
        ContaCorrente contaCorrente = this.localizarConta(numero);
        return contaCorrente.emitirExtrato();
    }

    public String getNome() {
        return nome;
    }

    // Método auxiliar para listar contas (para debug)
    public void listarContas() {
        System.out.println("\n=== CONTAS CADASTRADAS ===");
        for (ContaCorrente conta : contas.values()) {
            System.out.println("Conta: " + conta.getNumeroConta() + " - Saldo: R$ " + conta.getSaldo());
        }
    }
}