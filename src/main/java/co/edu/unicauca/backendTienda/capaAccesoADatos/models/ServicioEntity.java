package co.edu.unicauca.backendTienda.capaAccesoADatos.models;


import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class ServicioEntity {

    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer tiempoDuracion;
    private Boolean disponible;

    private CategoriaEntity objCategoria;

    //Guardamos los barberos como lista de strings
    private List<String> barberosAsignados;

    //Aquí guardaremos SOLO el nombre de la imagen o la ruta relativa
    private String imagen;

    public ServicioEntity(){

    }

}
