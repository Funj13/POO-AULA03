public class ContaCorrente {
    private String numeroCC;
    private String nomeTitular;
    private String cpfTitular;
    private double saldo;
    private double limite;
    
    public ContaCorrente(String numeroCC, String nomeTitular, String cpfTitular, double saldoInicial, double limite) {
        this.numeroCC = numeroCC;
        this.nomeTitular = nomeTitular;
        this.cpfTitular = cpfTitular;
        this.saldo = saldoInicial;
        this.limite = limite;
    }
    
    public boolean depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor de depósito deve ser positivo!");
            return false;
        }
        this.saldo += valor;
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
        System.out.println("Saldo atual: R$ " + String.format("%.2f", this.saldo));
        return true;
    }
    
    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor de saque deve ser positivo!");
            return false;
        }
        
        if (valor > (this.saldo + this.limite)) {
            System.out.println("Erro: Saldo insuficiente!");
            System.out.println("Saldo disponível: R$ " + String.format("%.2f", this.saldo + this.limite));
            return false;
        }
        
        this.saldo -= valor;
        
        if (this.saldo < 0) {
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado. Limite utilizado!");
        } else {
            System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
        }
        System.out.println("Saldo atual: R$ " + String.format("%.2f", this.saldo));
        return true;
    }
    
    public boolean transferir(double valor, ContaCorrente contaDestino) {
        if (contaDestino == null) {
            System.out.println("Erro: Conta destino inválida!");
            return false;
        }
        
        if (valor <= 0) {
            System.out.println("Erro: O valor de transferência deve ser positivo!");
            return false;
        }
        
        if (valor > (this.saldo + this.limite)) {
            System.out.println("Erro: Saldo insuficiente para transferência!");
            return false;
        }
        
        this.saldo -= valor;
        
        contaDestino.saldo += valor;
        
        System.out.println("Transferência de R$ " + String.format("%.2f", valor) + " realizada com sucesso!");
        System.out.println("Para: " + contaDestino.nomeTitular + " (CC: " + contaDestino.numeroCC + ")");
        System.out.println("Seu saldo atual: R$ " + String.format("%.2f", this.saldo));
        System.out.println("Saldo de " + contaDestino.nomeTitular + ": R$ " + String.format("%.2f", contaDestino.saldo));
        return true;
    }
    
    public void exibirInfoConta() {
        System.out.println("\n===== INFORMAÇÕES DA CONTA =====");
        System.out.println("Número CC: " + this.numeroCC);
        System.out.println("Titular: " + this.nomeTitular);
        System.out.println("CPF: " + this.cpfTitular);
        System.out.println("Saldo: R$ " + String.format("%.2f", this.saldo));
        System.out.println("Limite: R$ " + String.format("%.2f", this.limite));
        System.out.println("Saldo + Limite: R$ " + String.format("%.2f", this.saldo + this.limite));
        System.out.println("================================\n");
    }
    
    public String getNumeroCC() {
        return numeroCC;
    }
    
    public String getNomeTitular() {
        return nomeTitular;
    }
    
    public String getCpfTitular() {
        return cpfTitular;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public double getLimite() {
        return limite;
    }
}

public class ex1 {
    public static void main(String[] args) {
        ContaCorrente conta1 = new ContaCorrente("12345-6", "Caique Pires", "123.456.789-10", 1000.0, 500.0);
        ContaCorrente conta2 = new ContaCorrente("66666-4", "Marcel Mello", "987.654.321-00", 500.0, 300.0);
        
        System.out.println("===== TESTE DE CONTA CORRENTE =====\n");
        
        conta1.exibirInfoConta();
        conta2.exibirInfoConta();
        
        System.out.println("--- TESTE DE DEPÓSITO ---");
        conta1.depositar(500.0);
        conta1.exibirInfoConta();
        
        System.out.println("--- TESTE DE SAQUE VÁLIDO ---");
        conta1.sacar(800.0);
        conta1.exibirInfoConta();
        
        System.out.println("--- TESTE DE SAQUE INVÁLIDO (valor negativo) ---");
        conta1.sacar(-100.0);
        
        System.out.println("--- TESTE DE SAQUE QUE ULTRAPASSA SALDO + LIMITE ---");
        conta1.sacar(3000.0);
        conta1.exibirInfoConta();
        
        System.out.println("--- TESTE DE SAQUE USANDO O LIMITE ---");
        conta1.sacar(400.0);
        conta1.exibirInfoConta();
        
        System.out.println("--- TESTE DE TRANSFERÊNCIA VÁLIDA ---");
        conta1.transferir(200.0, conta2);
        conta1.exibirInfoConta();
        conta2.exibirInfoConta();
        
        System.out.println("--- TESTE DE TRANSFERÊNCIA INVÁLIDA (saldo insuficiente) ---");
        conta1.transferir(5000.0, conta2);
        
        System.out.println("--- TESTE DE TRANSFERÊNCIA PARA CONTA NULA ---");
        conta2.transferir(100.0, null);
        
        System.out.println("--- TESTE DE DEPÓSITO INVÁLIDO (valor negativo) ---");
        conta2.depositar(-50.0);
        
        System.out.println("--- SALDOS FINAIS ---");
        conta1.exibirInfoConta();
        conta2.exibirInfoConta();
    }
}
