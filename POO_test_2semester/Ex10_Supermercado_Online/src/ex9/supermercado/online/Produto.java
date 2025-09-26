/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex9.supermercado.online;

/**
 *
 * @author Admin
 */
//Problema: 
//Um supermercado online quer aplicar descontos progressivos em produtos: 
//5% para 3 ou mais itens, 10% para 5 ou mais, e 15% para 10 ou mais.
public class Produto {

    private String nome;
    private double preço;
    private int quantidade;

    public Produto(String nome, double preço, int quantidade) {
        this.nome = nome;
        this.preço = preço;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreço() {
        return preço;
    }

    public void setPreço(double preço) {
        this.preço = preço;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void ViewInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Preco: " + this.preço + " R$");
        System.out.println("Quantidade: " + this.quantidade);
        System.out.println("Preco Final: " + this.aplicarDesconto(quantidade) + " R$");
    }

    public double aplicarDesconto(int quantidade) {
        double valorTotal = this.preço * this.quantidade;
        double valordesconto = 0;

        if (this.quantidade >= 3) {
            valordesconto = (valorTotal * 5 / 100);
        } else if (this.quantidade >= 5) {
            valordesconto = (valorTotal * 10) / 100;
        } else if (this.quantidade >= 10) {
            valordesconto = (valorTotal * 15) / 100;
        }

        double preçoFinal = valorTotal - valordesconto;
        return preçoFinal;

    }
}
