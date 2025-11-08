package co.edu.unicauca.backendTienda.fachadaServices.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class ServicioDTOPeticion {
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer tiempoDuracion;
    private Boolean disponible;
    private String imagen;
    private List<String> barberosAsignados;

    private CategoriaDTOPeticion objCategoria;

	public ServicioDTOPeticion(){
		
	}
}
