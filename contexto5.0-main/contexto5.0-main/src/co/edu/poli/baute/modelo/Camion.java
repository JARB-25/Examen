package co.edu.poli.baute.modelo;

import java.io.Serializable;

public class Camion implements Serializable {


    private static final long serialVersionUID = 1L;

    private Camion[] camion;
    
    private String mercancia;

    public Camion (String mercancia){
        this.mercancia = mercancia;
    }

    @return 
    public String obtenerInformacionCamion(){
        return "Camion Generico";
    }

}