package co.edu.unicauca.backendTienda.capaAccesoADatos.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaEntity {
    private Integer id;
    private String nombre; 
}