/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex7.aplicativo.de.mobilidade.urbana;

/**
 *
 * @author Admin
 */
//Problema: 
//Um aplicativo de transporte precisa calcular o valor de uma corrida com base na 
//distância percorrida e em uma tarifa dinâmica que pode variar.
public class Corrida {

    private double distanciaPercorrida, tarifaBase, multiplicadorTarifa;
    private static final double preçoKm = 2.50;

    public Corrida(double distanciaPercorrida, double tarifaBase, double multiplicadorTarifa) {
        this.distanciaPercorrida = distanciaPercorrida;
        this.tarifaBase = tarifaBase;
        this.multiplicadorTarifa = multiplicadorTarifa;
    }

    public double getDistanciaPercorrida() {
        return distanciaPercorrida;
    }

    public void setDistanciaPercorrida(double distanciaPercorrida) {
        this.distanciaPercorrida = distanciaPercorrida;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double getMultiplicadorTarifa() {
        return multiplicadorTarifa;
    }

    public void setMultiplicadorTarifa(double multiplicadorTarifa) {
        this.multiplicadorTarifa = multiplicadorTarifa;
    }

    public void ViewInfo() {
        System.out.println("Distancia Percorrida: " + this.distanciaPercorrida + "km");
        System.out.println("Tarifa Base: " + this.tarifaBase + " R$");
        System.out.println("Multiplicador de Tarifa: " + this.multiplicadorTarifa + " R$");
        System.out.println("Valor final: " + this.calcularValorTotal() + " R$");
    }

    public double calcularValorTotal() {
        double custoDistancia = this.distanciaPercorrida * preçoKm * this.multiplicadorTarifa;
        double valorFinal = this.tarifaBase + custoDistancia;
        return valorFinal;
    }
}
