import br.univali.cc.prog3.banco.dominio.Banco;
import br.univali.cc.prog3.banco.dominio.NumeroContaDuplicadoException;
import br.univali.cc.prog3.banco.dominio.ValorInvalidoException;
import br.univali.cc.prog3.banco.dominio.ContaInexistenteException;

public class Teste {

    public static void main(String[] args) {
        try {
            Banco banco = new Banco("Banco de Teste", 999);
            System.out.println("Banco " + banco.getNome() + " criado.");

            // Teste de criação de conta
            banco.criarConta(123, 100.0);
            System.out.println("Conta 123 criada com saldo de R$ 100.0");

            // Teste de depósito
            banco.depositar(123, 50.0);
            System.out.println("Depositado R$ 50.0 na conta 123.");

            // Teste de extrato
            String extrato = banco.emitirExtrato(123);
            System.out.println(extrato);

            // Verificar o saldo
            if (extrato.contains("Saldo final R$ 150.0")) {
                System.out.println("Teste de saldo: SUCESSO");
            } else {
                System.out.println("Teste de saldo: FALHA");
            }

        } catch (NumeroContaDuplicadoException | ValorInvalidoException | ContaInexistenteException e) {
            System.err.println("Erro durante o teste: " + e.getMessage());
        }
    }
}
