import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta3 = new ContaBancaria("João", "001");
        ContaBancaria conta2 = new ContaBancaria("Maria", "002");
        ContaBancaria conta1 = new ContaBancaria("Pedro", "003");

        conta1.depositar(new BigDecimal(2000));

        conta1.transferir(new BigDecimal(1020), conta2);

        conta2.transferir(new BigDecimal(100), conta3);
        
        System.out.println("Contas: " + ContaBancaria.getTotalContas());
        System.out.println("Transferências: " + ContaBancaria.getTotalTransferencias());
    }
};
