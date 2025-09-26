/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exx4.sistema.de.gestão.de.salas.de.cinema;

/**
 *
 * @author Admin
 */
//Problema: 
//Um cinema precisa gerenciar suas salas de exibição, 
//registrando o número da sala, a capacidade de público e a tecnologia de exibição (2D, 3D, IMAX).
public class SalaDeCinema {

    //attributes
    private int numero;
    private int capac_publico;
    private String tipoTecnologia;

    public SalaDeCinema(int numero, int capac_publico, String tipoTecnologia) {
        this.numero = numero;
        this.capac_publico = capac_publico;
        this.tipoTecnologia = tipoTecnologia;
    }

    public SalaDeCinema() {
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapac_publico() {
        return capac_publico;
    }

    public void setCapac_publico(int capac_publico) {
        this.capac_publico = capac_publico;
    }

    public String getTipoTecnologia() {
        return tipoTecnologia;
    }

    public void setTipoTecnologia(String tipoTecnologia) {
        this.tipoTecnologia = tipoTecnologia;
    }

    public void ViewInfo() {
        System.out.println("Numero de Sala: " + this.numero);
        System.out.println("Capacidade de Pessoas: " + this.capac_publico);
        System.out.println("Tecnologia de Exibicao: " + this.tipoTecnologia);
    }
}
