import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transacao {
    private final String tipo;
    private final String origem;
    private final String destino;
    private final BigDecimal valor;
    private final LocalDateTime dataHora;

    public Transacao (String tipo, String origem, String destino, BigDecimal valor) {
        this.tipo = tipo;
        this.origem = origem;
        this.destino = destino;
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
    }

    public String getTipo(){
        return this.tipo;
    }

    public String getOrigem(){
        return this.origem;
    }

    public String getDestino(){
        return this.destino;
    }

    public BigDecimal getValor(){
        return this.valor;
    }

    public LocalDateTime getdataHora(){
        return this.dataHora;
    }

}