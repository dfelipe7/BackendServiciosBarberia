package co.edu.unicauca.backendTienda.fachadaServices.services;


import java.util.List;

import co.edu.unicauca.backendTienda.fachadaServices.DTO.CategoriaDTORespuesta;

public interface ICategoriaService {
    public List<CategoriaDTORespuesta> findAll();
}
