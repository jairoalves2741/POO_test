/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex4.instituição.financeira;

/**
 *
 * @author Admin
 */
//Problema: 
//Uma instituição financeira precisa verificar se um cliente pode realizar um saque. 
//A verificação deve considerar tanto o saldo disponível na conta quanto um limite de crédito
public class ContaBancaria {

    private double saldo, limiteCredito, saque;

    public double getSaque() {
        return saque;
    }

    public void setSaque(double saque) {
        this.saque = saque;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    public ContaBancaria(double saldo, double limiteCredito, double saque) {
        this.saldo = saldo;
        this.limiteCredito = limiteCredito;
        this.saque = saque;
    }

    public void ViewInfo() {
        System.out.println("Saldo: " + this.saldo + " R$");
        System.out.println("Limite de Credito: " + this.limiteCredito + " R$");
        System.out.println("Saque desejado: " + this.saque + " R$");

    }

    public double verificarSaque() {
        double soma_saque = this.saldo + this.limiteCredito;
        if (soma_saque < this.saque) {
            System.out.println("Saldo insufiente para saque.");
        } else {
            System.out.println("Saldo disponivel para saque!");
        }
        return soma_saque;
    }
}
