package avaliacoes.avaliacao02.questao04;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// Encapsulamento de contas de poupança
public class ContaPoupanca {

    private int numero;         // número da conta
    private  double saldo;      // saldo corrente da conta

    // Construtor
    public ContaPoupanca(int numero)  throws IllegalArgumentException {
        if (numero <= 0){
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

}