import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class ContaBancaria {
    private String nome;
    private int numeroConta;
    private BigDecimal saldo;
    private List<Transacao> historico;

    public ContaBancaria(String nome, int numeroConta) {
        this.nome = nome;
        this.numeroConta = numeroConta;
        this.saldo = BigDecimal.ZERO;
        this.historico = new ArrayList<>();
    }

    public String getNome() {
        return this.nome;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public BigDecimal getSaldo() {
        return this.saldo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Transacao> getHistorico() {
        return this.historico;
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
        if (this == destinatario && this.numeroConta == destinatario.getNumeroConta()) {
            System.out.println(" Não foi possível realizar essa transferência. ");
        } else if (valor != null && valor.compareTo(BigDecimal.ZERO) > 0 && this.saldo.compareTo(valor) >= 0
                && destinatario != null) {
            this.saldo = this.saldo.subtract(valor);
            destinatario.depositar(valor);
            String origemStr = String.valueOf(this.numeroConta);
            String destinoStr = String.valueOf(destinatario.getNumeroConta());
            Transacao transacao = new Transacao("TRANSFERENCIA", origemStr, destinoStr, valor);

            this.historico.add(transacao);
            destinatario.historico.add(transacao);
            System.out.println(" Sua transferência no valor de R$ " + valor + "foi realizada. ");
        } else {
            System.out.println(" Não foi possível realizar sua transferência ");
        }
    }
};