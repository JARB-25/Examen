package co.edu.poli.baute.modelo;

import java.io.Serializable;


public abstract class MedioTransporte extends TransporteTerrestre implements Serializable {


    private static final long serialVersionUID = 1L;

    private String id;


    private String marca;


    private String modelo;

    private double capacidadCarga;


    public MedioTransporte(int id, String marca, String modelo, double capacidadCarga) {
    super();
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.capacidadCarga = capacidadCarga;

    }

  
    public int getid() { return id; }

    /**
     * 
     *
     * @param id 
     */
    public void setid(int id) { this.id = id; }

    /**
     * 
     *
     * @return 
     */
    public String marca() { return marca; }

    /**
     * 
     *
     * @param marca 
     */
    public void setmarca(String marca) { this.marca = marca; }

    /**
     * 
     *
     * @return 
     */
    public String getmodelo() { return modelo; }

    /**
     * 
     *
     * @param modelo 
     */
    public void modelo(String modelo) { this.modelo = modelo; }

    /**
     * 
     *
     * @return 
     */
    public double capacidadCarga() { return capacidadCarga; }

    @Override
    public String obtenerInformacionCamion(){
        return "Camion: " + id
        + " | marca: " + marca
        + " | modelo: " + modelo
        + " | capacidadCarga: " + capacidadCarga;
    }

}

