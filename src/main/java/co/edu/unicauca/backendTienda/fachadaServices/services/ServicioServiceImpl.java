package co.edu.unicauca.backendTienda.fachadaServices.services;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import co.edu.unicauca.backendTienda.capaAccesoADatos.models.ServicioEntity;
import co.edu.unicauca.backendTienda.capaAccesoADatos.repositories.ServicioRepositoryBaseDatos;
import co.edu.unicauca.backendTienda.fachadaServices.DTO.ServicioDTOPeticion;
import co.edu.unicauca.backendTienda.fachadaServices.DTO.ServicioDTORespuesta;

@Service
public class ServicioServiceImpl implements IServicioService {

    private final ServicioRepositoryBaseDatos servicioAccesoBaseDatos;	
    private final ModelMapper modelMapper;

    public ServicioServiceImpl(ServicioRepositoryBaseDatos servicioAccesoBaseDatos, ModelMapper modelMapper) {
        this.servicioAccesoBaseDatos = servicioAccesoBaseDatos;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<ServicioDTORespuesta> findAll() {
        Optional<Collection<ServicioEntity>> serviciosEntityOpt = this.servicioAccesoBaseDatos.findAll();

        if (serviciosEntityOpt.isEmpty()) {
            return List.of();
        }

        Collection<ServicioEntity> serviciosEntity = serviciosEntityOpt.get();
        return this.modelMapper.map(serviciosEntity, new TypeToken<List<ServicioDTORespuesta>>() {}.getType());
    }

    @Override
    public ServicioDTORespuesta findById(Integer id) {
        Optional<ServicioEntity> optionalServicio = this.servicioAccesoBaseDatos.findById(id);
        return optionalServicio.map(servicioEntity ->
            this.modelMapper.map(servicioEntity, ServicioDTORespuesta.class)
        ).orElse(null);
    }

    @Override
    public ServicioDTORespuesta save(ServicioDTOPeticion servicio) {
        // Convertimos el DTO de petición a entidad
        ServicioEntity servicioEntity = this.modelMapper.map(servicio, ServicioEntity.class);

        // Por defecto, un nuevo servicio estará disponible
        //servicioEntity.setDisponible(true);
        System.out.println(" Barberos asignados recibidos: " + servicioEntity.getBarberosAsignados());

        ServicioEntity objServicioEntity = this.servicioAccesoBaseDatos.save(servicioEntity);

        return this.modelMapper.map(objServicioEntity, ServicioDTORespuesta.class);
    }
    
@Override
public ServicioDTORespuesta update(Integer id, ServicioDTOPeticion servicio) {
    ServicioEntity servicioActualizado = null;
    Optional<ServicioEntity> servicioEntityOp = this.servicioAccesoBaseDatos.findById(id);

    if (servicioEntityOp.isPresent()) {
        ServicioEntity objServicioDatosNuevos = servicioEntityOp.get();

        //  Actualizamos los campos editables
        objServicioDatosNuevos.setNombre(servicio.getNombre());
        objServicioDatosNuevos.setDescripcion(servicio.getDescripcion());
        objServicioDatosNuevos.setPrecio(servicio.getPrecio());
        objServicioDatosNuevos.setTiempoDuracion(servicio.getTiempoDuracion());
        objServicioDatosNuevos.setDisponible(servicio.getDisponible());

        objServicioDatosNuevos.setImagen(servicio.getImagen());
        objServicioDatosNuevos.setBarberosAsignados(servicio.getBarberosAsignados());

        //  Actualizamos solo el id de la categoría (como en la guía)
        if (objServicioDatosNuevos.getObjCategoria() != null) {
            objServicioDatosNuevos.getObjCategoria().setId(servicio.getObjCategoria().getId());
            objServicioDatosNuevos.getObjCategoria().setNombre("");
        }

        // 🔹 Guardamos los cambios
        Optional<ServicioEntity> optionalServicio = this.servicioAccesoBaseDatos.update(id, objServicioDatosNuevos);
        if (optionalServicio.isPresent()) {
            servicioActualizado = optionalServicio.get();
        }
    }

    return this.modelMapper.map(servicioActualizado, ServicioDTORespuesta.class);
}
 @Override
    public boolean delete(Integer id) {
        return this.servicioAccesoBaseDatos.delete(id);
    }

    @Override
public List<ServicioDTORespuesta> findByCategoria(Integer idCategoria) {
    Optional<Collection<ServicioEntity>> serviciosOpt = this.servicioAccesoBaseDatos.findByCategoria(idCategoria);

    if (serviciosOpt.isEmpty()) {
        return List.of();
    }

    Collection<ServicioEntity> serviciosEntity = serviciosOpt.get();
    return this.modelMapper.map(serviciosEntity, new TypeToken<List<ServicioDTORespuesta>>() {}.getType());
}

}
