package co.edu.poli.baute.servicios;

import co.edu.poli.riaño.modelo.MedioTransporte;
import co.edu.poli.riaño.modelo.Camion;

 * @see MedioTransporte
 * @see Camion
public class ServicioCamion {


 public void mostrarInformacionCamion(Camion cam) {
        System.out.println("  [Polimorfismo - parametro Camion]");
        System.out.println("  Tipo real del objeto : " + cam.getClass().getSimpleName());
        System.out.println("  obtenerInformacion() : " + cam.obtenerInformacion());
    }
    return nuevoCamion;
}   
       