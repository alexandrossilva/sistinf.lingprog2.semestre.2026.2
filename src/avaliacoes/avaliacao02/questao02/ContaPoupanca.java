package avaliacoes.avaliacao02.questao02;

// Encapsulamento de contas de poupança
public class ContaPoupanca {

    private int numero;         // número da conta
    private  double saldo;      // saldo corrente da conta

    // Construtor
    public ContaPoupanca(int numero)  throws IllegalArgumentException {
        if (numero <= 0) {
            throw new IllegalArgumentException("Número da conta de poupança deve ser positivo!");
        }
        else {
            this.numero = numero;   // inicialização de número de acordo com parâmetro
            this.saldo = 0;         // inicialização de saldo
        }
    }

    // Retorno de número da conta
    public int getNumero() {
        return numero;
    }

    // Retorno de saldo da conta
    public double getSaldo() {
        return saldo;
    }

    // Operação de depósito
    public void depositar(double quantia) throws IllegalArgumentException {
        if (quantia <= 0) {
            throw new IllegalArgumentException("Quantia a ser depositada deve ser um valor positivo!");
        }
        else {
            saldo = saldo + quantia;
        }
    }

    // Atualização de saldo com base em taxa percentual de rendimento
    public void atualizarSaldo(double taxa) {
        if (taxa <= 0) {
            throw new IllegalArgumentException("Taxa de rendimento deve ser um valor positivo!");
        }
        else {
            double rendimento = saldo * (taxa / 100);
            saldo = saldo + rendimento;
        }
    }

}