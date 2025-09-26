/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex5.sistema.de.gestão.de.produtos.de.e.commerce;

/**
 *
 * @author Admin
 */

//Problema: 
//Uma loja online precisa manter um catálogo de produtos, registrando o nome, 
//o preço e a quantidade disponível em estoque de cada item
public class Produtos {

    private String nome;
    private double preço;
    private int quant_estoque;

    public Produtos(String nome, double preço, int quant_estoque) {
        this.nome = nome;
        this.preço = preço;
        this.quant_estoque = quant_estoque;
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

    public int getQuant_estoque() {
        return quant_estoque;
    }

    public void setQuant_estoque(int quant_estoque) {
        this.quant_estoque = quant_estoque;
    }

    public void ViewInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Preco: " + this.preço + " R$");
        System.out.println("Quantidade em Estoque: " + this.quant_estoque);

    }

}
