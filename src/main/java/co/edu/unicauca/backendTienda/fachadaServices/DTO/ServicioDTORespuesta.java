package co.edu.unicauca.backendTienda.fachadaServices.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServicioDTORespuesta {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer tiempoDuracion;
    private Boolean disponible;
    private String imagen;
    private List<String> barberosAsignados;

    private CategoriaDTORespuesta objCategoria;
}
