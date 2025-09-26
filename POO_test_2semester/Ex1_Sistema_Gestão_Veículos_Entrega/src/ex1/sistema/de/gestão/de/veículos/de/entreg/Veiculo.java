/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex1.sistema.de.gestão.de.veículos.de.entreg;

/**
 *
 * @author Admin
 */
//Problema: 
//Uma empresa de entregas precisa gerenciar sua frota de veículos. 
//Para isso, é essencial registrar informações como modelo, 
//placa e capacidade de carga de cada carro, caminhão ou moto.
public class Veiculo {

    private String modelo;
    private String placa;
    private double capacidadeDeCarga;

    //CONSTRUCT
    public Veiculo(String modelo, String placa, double capacidadeDeCarga) {
        this.modelo = modelo;
        this.placa = placa;
        this.capacidadeDeCarga = capacidadeDeCarga;
    }

    //access method Getter
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    ////access method Setter
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getCapacidadeDeCarga() {
        return capacidadeDeCarga;
    }

    public void setCapacidadeDeCarga(double capacidadeDeCarga) {
        this.capacidadeDeCarga = capacidadeDeCarga;
    }

    public void ViewInfo() {
        System.out.println("Modelo de Veiculo: " + this.getModelo());
        System.out.println("Placa: " + this.getPlaca());
        System.out.println("Capacidade de Carga: " + this.capacidadeDeCarga + "Kg");

    }
}
