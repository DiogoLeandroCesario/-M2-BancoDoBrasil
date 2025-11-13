package br.univali.cc.prog3.banco.dominio;

import java.util.ArrayList;
import java.util.List;

public class ContaCorrente {
    private boolean especial;
    private double limite;
    private int numero;
    private double saldo;
    private List<Movimentacao> movimentacoes; // Usando List em vez de array

    public ContaCorrente(int numero, double saldoInicial) {
        this.especial = false;
        this.limite = 0;
        this.numero = numero;
        this.saldo = saldoInicial;
        this.movimentacoes = new ArrayList<>();
        this.criarMovimentacao("Saldo inicial", 'C', saldoInicial);
    }

    public ContaCorrente(int numero, double saldoInicial, double limite) {
        this.especial = true;
        this.limite = limite;
        this.numero = numero;
        this.saldo = saldoInicial;
        this.movimentacoes = new ArrayList<>();
        this.criarMovimentacao("Saldo inicial", 'C', saldoInicial);
    }

    public int getNumeroConta() {
        return this.numero;
    }

    public double getSaldo() {
        return this.saldo;
    }

    protected boolean depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            this.criarMovimentacao("Depósito", 'C', valor);
            return true;
        }
        return false;
    }

    protected boolean sacar(double valor) {
        if (this.saldo + this.limite >= valor && valor > 0) {
            this.saldo -= valor;
            this.criarMovimentacao("Saque", 'D', valor);
            return true;
        }
        return false;
    }

    private void criarMovimentacao(String descricao, char tipo, double valor) {
        movimentacoes.add(new Movimentacao(descricao, tipo, valor));
    }

    protected String emitirExtrato() {
        String extrato = "Extrato bancário C/C " + numero;
        for(Movimentacao movimentacao : movimentacoes){
            extrato += "\n" + movimentacao.getMovimentacao();
        }
        extrato += "\n Saldo final R$ " + this.saldo;
        if (especial) {
            extrato += "\n Limite R$ " + this.limite;
            extrato += "\n Saldo + Limite R$ " + (this.saldo + this.limite);
        }
        return extrato;
    }
}