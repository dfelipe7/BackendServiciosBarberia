package co.edu.unicauca.backendTienda.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Ruta real donde se guardan las imágenes
        Path rutaImagenes = Paths.get("src/main/resources/static/uploads/imagenesServicios/");
        String rutaAbsoluta = rutaImagenes.toFile().getAbsolutePath();

        // Mapeo para que se sirvan desde: http://localhost:5000/uploads/imagenesServicios/archivo.jpg
        registry.addResourceHandler("/uploads/imagenesServicios/**")
                .addResourceLocations("file:" + rutaAbsoluta + "/");
    }
}
