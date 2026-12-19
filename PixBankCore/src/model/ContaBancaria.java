import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.util.Collections;

public class ContaBancaria {
    private String titular;
    private String numeroConta;
    private BigDecimal saldo;
    private List<Transacao> historico;
    private static int totalContas = 0;
    private static int totalTransferencias = 0;

    public ContaBancaria(String titular, String numeroConta) {
        ContaBancaria.totalContas++;
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = BigDecimal.ZERO;
        this.historico = new ArrayList<>();

    }

    public static int getTotalContas() {
        return ContaBancaria.totalContas;
    }

    public static int getTotalTransferencias() {
        return ContaBancaria.totalTransferencias;
    }

    public String getTitular() {
        return this.titular;
    }

    public String getNumeroConta() {
        return this.numeroConta;
    }

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    public void setTitular(String titular) {
        if (titular != null) {
            this.titular = titular;
        }
    }

    public List<Transacao> getHistorico() {
        return Collections.unmodifiableList(this.historico);
    }

    public void consultarHistorico() {
        System.out.println("=== Histórico da Conta: " + this.numeroConta + " ===");
        if (this.historico.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        }
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        for (Transacao tran : this.historico) {
            String Data = tran.getdataHora().format(formatador);

            System.out.println(
                    Data + " | " +
                            tran.getTipo() + " | " +
                            "Origem: " + tran.getOrigem() + " -> " +
                            "Destino: " + tran.getDestino() + " -> " +
                            "Valor: R$ " + tran.getValor());
        }
    }

    public void depositar(BigDecimal valor) {
        if (valor != null && valor.compareTo(BigDecimal.ZERO) > 0) {
            this.saldo = this.saldo.add(valor);
            String contaStr = String.valueOf(this.numeroConta);
            this.historico.add(new Transacao("DEPOSITO", contaStr, contaStr, valor));
            System.out.println("Depósito de R$ " + valor + " realizado!");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(BigDecimal valor) {
        if (valor != null && valor.compareTo(BigDecimal.ZERO) > 0 && this.saldo.compareTo(valor) >= 0) {
            this.saldo = this.saldo.subtract(valor);
            String contaStr = String.valueOf(this.numeroConta);
            this.historico.add(new Transacao("SACAR", contaStr, contaStr, valor));
            System.out.println("Saque de R$ " + valor + " realizado!");

        } else {
            System.out.println("Valor inválido ou saldo insuficiente.");
        }
    }

    public void transferir(BigDecimal valor, ContaBancaria destinatario) {
        if (this == destinatario) {
            System.out.println(" Não é possível transferir para a propria conta. ");
            return;
        }
        if (destinatario == null) {
            System.out.println(" Não é possível transferir para ninguem. ");
            return;
        } else if (valor != null && valor.compareTo(BigDecimal.ZERO) > 0 && this.saldo.compareTo(valor) >= 0
                && destinatario != null) {
            this.saldo = this.saldo.subtract(valor);
            destinatario.saldo = destinatario.saldo.add(valor);
            String origemStr = String.valueOf(this.numeroConta);
            String destinoStr = String.valueOf(destinatario.getNumeroConta());
            Transacao transacao = new Transacao("TRANSFERENCIA", origemStr, destinoStr, valor);

            this.historico.add(transacao);
            destinatario.historico.add(transacao);
            ContaBancaria.totalTransferencias++;
            System.out.println(" Sua transferência no valor de R$ " + valor + "foi realizada. ");
        } else {
            System.out.println(" Não foi possível realizar sua transferência ");
        }
    }
};