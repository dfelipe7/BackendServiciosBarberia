package co.edu.unicauca.backendTienda.capaControladores;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.edu.unicauca.backendTienda.fachadaServices.DTO.CategoriaDTOPeticion;
import co.edu.unicauca.backendTienda.fachadaServices.DTO.ServicioDTOPeticion;
import co.edu.unicauca.backendTienda.fachadaServices.DTO.ServicioDTORespuesta;
import co.edu.unicauca.backendTienda.fachadaServices.services.IServicioService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class ServicioRestController {

    @Autowired
    private IServicioService servicioService;

    @GetMapping("/servicios")
    public List<ServicioDTORespuesta> listarServicios() {			
        return servicioService.findAll();
    }

    @GetMapping("/servicios/{id}")
    public ServicioDTORespuesta consultarServicio(@PathVariable Integer id) {
        return servicioService.findById(id);
    }


    ///ENDPOINT PARA CREAR EL SERVICIO
@PostMapping(value = "/servicios", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
public ServicioDTORespuesta crearServicio(
    @RequestParam("nombre") String nombre,
    @RequestParam("descripcion") String descripcion,
    @RequestParam("precio") Double precio,
    @RequestParam("tiempoDuracion") Integer tiempoDuracion,
    @RequestParam("disponible") String disponibleStr, 
    @RequestParam("categoriaId") Integer categoriaId,
    @RequestParam(value = "imagen", required = false) MultipartFile imagen,
    @RequestParam(value = "barberosAsignados", required = false) List<String> barberosAsignados
) throws IOException {

    boolean disponible = "true".equalsIgnoreCase(disponibleStr);

    System.out.println(" Valor recibido para disponible: " + disponibleStr + " → convertido a " + disponible);

    String nombreArchivo = null;

    if (imagen != null && !imagen.isEmpty()) {
        Path rutaCarpeta = Paths.get("src/main/resources/static/uploads/imagenesServicios/");
        if (!Files.exists(rutaCarpeta)) {
            Files.createDirectories(rutaCarpeta);
        }

        nombreArchivo = System.currentTimeMillis() + "_" + imagen.getOriginalFilename();
        Path rutaArchivo = rutaCarpeta.resolve(nombreArchivo);
        Files.copy(imagen.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);
    }

    ServicioDTOPeticion dto = new ServicioDTOPeticion();
    dto.setNombre(nombre);
    dto.setDescripcion(descripcion);
    dto.setPrecio(precio);
    dto.setTiempoDuracion(tiempoDuracion);
    dto.setDisponible(disponible); // ← ahora sí es el valor correcto
    dto.setImagen(nombreArchivo);
    dto.setBarberosAsignados(barberosAsignados);
    dto.setObjCategoria(new CategoriaDTOPeticion(categoriaId));

    return servicioService.save(dto);
}



    //  Actualizar servicio con posibilidad de nueva imagen
    @PutMapping(value = "/servicios/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ServicioDTORespuesta actualizarServicio(
        @PathVariable Integer id,
        @RequestParam("nombre") String nombre,
        @RequestParam("descripcion") String descripcion,
        @RequestParam("precio") Double precio,
        @RequestParam("tiempoDuracion") Integer tiempoDuracion,
        @RequestParam("disponible") Boolean disponible,
        @RequestParam("categoriaId") Integer categoriaId,
        @RequestParam(value = "imagen", required = false) MultipartFile imagen,
        @RequestParam(value = "barberosAsignados", required = false) List<String> barberosAsignados
    ) throws IOException {

        String nombreArchivo = null;

        if (imagen != null && !imagen.isEmpty()) {
            Path rutaCarpeta = Paths.get("src/main/resources/static/uploads/imagenesServicios/");
            if (!Files.exists(rutaCarpeta)) {
                Files.createDirectories(rutaCarpeta);
            }

            nombreArchivo = System.currentTimeMillis() + "_" + imagen.getOriginalFilename();
            Path rutaArchivo = rutaCarpeta.resolve(nombreArchivo);
            Files.copy(imagen.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);
        } else {
            // Si no se envía una imagen nueva, mantenemos la anterior
            ServicioDTORespuesta servicioActual = servicioService.findById(id);
            nombreArchivo = servicioActual != null ? servicioActual.getImagen() : null;
        }

        ServicioDTOPeticion dto = new ServicioDTOPeticion();
        dto.setNombre(nombre);
        dto.setDescripcion(descripcion);
        dto.setPrecio(precio);
        dto.setTiempoDuracion(tiempoDuracion);
        dto.setDisponible(disponible);
        dto.setImagen(nombreArchivo);
        dto.setBarberosAsignados(barberosAsignados);
        dto.setObjCategoria(new CategoriaDTOPeticion(categoriaId));

        return servicioService.update(id, dto);
    }

    @DeleteMapping("/servicios/{id}")
    public Boolean eliminarServicio(@PathVariable Integer id) {
        ServicioDTORespuesta servicioActual = servicioService.findById(id);
        if (servicioActual != null) {
            return servicioService.delete(id);
        }
        return false;
    }

    @GetMapping("/servicios/categoria/{idCategoria}")
public List<ServicioDTORespuesta> listarServiciosPorCategoria(@PathVariable Integer idCategoria) {
    return servicioService.findByCategoria(idCategoria);
}

}
