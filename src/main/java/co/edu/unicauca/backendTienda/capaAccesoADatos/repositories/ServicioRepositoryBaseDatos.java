package co.edu.unicauca.backendTienda.capaAccesoADatos.repositories;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import co.edu.unicauca.backendTienda.capaAccesoADatos.models.CategoriaEntity;
import co.edu.unicauca.backendTienda.capaAccesoADatos.models.ServicioEntity;
import co.edu.unicauca.backendTienda.capaAccesoADatos.repositories.conexion.ConexionBD;

@Repository //El objeto creado se almacena en el contenedor de Spring
public class ServicioRepositoryBaseDatos {
    private final ConexionBD conexionABaseDeDatos;

    public ServicioRepositoryBaseDatos() {
        conexionABaseDeDatos = new ConexionBD();
    }

    /**
     * 
     * @author: Daniel Eduardo Paz Perafán
     * @version: 09/12/2024
     * @param cliente El parámetro encapsula la información del cliente a registrar
     *                en el sistema
     * @return si el cliente se registro correctamente, el método retorna el cliente
     *         con los datos registrados,null en caso contrario
     */

   public ServicioEntity save(ServicioEntity objServicio) {
    System.out.println("Registrando servicio en base de datos");
    ServicioEntity objServicioAlmacenado = null;
    int resultado = -1;

    try {
        conexionABaseDeDatos.conectar();

        PreparedStatement sentencia = null;
        String consulta = "INSERT INTO servicios(nombre, descripcion, precio, tiempo_duracion, disponible, imagen, idCategoria, barberos) VALUES(?,?,?,?,?,?,?,?)";
        sentencia = conexionABaseDeDatos.getConnection().prepareStatement(consulta, Statement.RETURN_GENERATED_KEYS);

        sentencia.setString(1, objServicio.getNombre());
        sentencia.setString(2, objServicio.getDescripcion());
        sentencia.setDouble(3, objServicio.getPrecio());
        sentencia.setInt(4, objServicio.getTiempoDuracion());
        sentencia.setBoolean(5, objServicio.getDisponible());
        sentencia.setString(6, objServicio.getImagen()); // ✅ Nombre de archivo
        sentencia.setInt(7, objServicio.getObjCategoria().getId());

        //  Convertir lista de barberos a texto separado por comas
        String barberosTexto = (objServicio.getBarberosAsignados() != null && !objServicio.getBarberosAsignados().isEmpty())
                ? String.join(",", objServicio.getBarberosAsignados())
                : null;
        sentencia.setString(8, barberosTexto);

        resultado = sentencia.executeUpdate();

        ResultSet generatedKeys = sentencia.getGeneratedKeys();
        if (generatedKeys.next()) {
            int idGenerado = generatedKeys.getInt(1);
            objServicio.setId(idGenerado);

            if (resultado == 1) {
                objServicioAlmacenado = this.findById(idGenerado).get();
            }
        }

        generatedKeys.close();
        sentencia.close();
        conexionABaseDeDatos.desconectar();

    } catch (SQLException e) {
        System.out.println("Error en la inserción: " + e.getMessage());
    }

    return objServicioAlmacenado;
}


public Optional<Collection<ServicioEntity>> findAll() {
    System.out.println("Listando servicios de base de datos");
    Collection<ServicioEntity> servicios = new LinkedList<>();

    conexionABaseDeDatos.conectar();
    try {
        String consulta = "SELECT s.id, s.nombre, s.descripcion, s.precio, s.tiempo_duracion, s.disponible, " +
                          "s.imagen, s.barberos, c.id AS idCategoria, c.nombreCategoria " +
                          "FROM servicios s JOIN categorias c ON s.idCategoria = c.id";

        PreparedStatement sentencia = conexionABaseDeDatos.getConnection().prepareStatement(consulta);
        ResultSet res = sentencia.executeQuery();

        while (res.next()) {
            ServicioEntity servicio = new ServicioEntity();
            servicio.setId(res.getInt("id"));
            servicio.setNombre(res.getString("nombre"));
            servicio.setDescripcion(res.getString("descripcion"));
            servicio.setPrecio(res.getDouble("precio"));
            servicio.setTiempoDuracion(res.getInt("tiempo_duracion"));
            servicio.setDisponible(res.getBoolean("disponible"));
            servicio.setImagen(res.getString("imagen"));

            //  Convertimos la cadena a lista
            String barberosTexto = res.getString("barberos");
            if (barberosTexto != null && !barberosTexto.isEmpty()) {
                servicio.setBarberosAsignados(List.of(barberosTexto.split(",")));
            } else {
                servicio.setBarberosAsignados(new LinkedList<>());
            }

            servicio.setObjCategoria(
                new CategoriaEntity(res.getInt("idCategoria"), res.getString("nombreCategoria"))
            );

            servicios.add(servicio);
        }

        sentencia.close();
        conexionABaseDeDatos.desconectar();

    } catch (SQLException e) {
        System.out.println("Error en la consulta: " + e.getMessage());
    }

    return servicios.isEmpty() ? Optional.empty() : Optional.of(servicios);
}



public Optional<ServicioEntity> findById(Integer idServicio) {
    System.out.println("Consultando servicio en la base de datos");
    ServicioEntity objServicio = null;

    conexionABaseDeDatos.conectar();
    try {
        String consulta = "SELECT s.id, s.nombre, s.descripcion, s.precio, s.tiempo_duracion, s.disponible, " +
                          "s.imagen, s.barberos, c.id AS idCategoria, c.nombreCategoria " +
                          "FROM servicios s JOIN categorias c ON s.idCategoria = c.id WHERE s.id=?";

        PreparedStatement sentencia = conexionABaseDeDatos.getConnection().prepareStatement(consulta);
        sentencia.setInt(1, idServicio);
        ResultSet res = sentencia.executeQuery();

        if (res.next()) {
            System.out.println("Servicio encontrado");

            objServicio = new ServicioEntity();
            objServicio.setId(res.getInt("id"));
            objServicio.setNombre(res.getString("nombre"));
            objServicio.setDescripcion(res.getString("descripcion"));
            objServicio.setPrecio(res.getDouble("precio"));
            objServicio.setTiempoDuracion(res.getInt("tiempo_duracion"));
            objServicio.setDisponible(res.getBoolean("disponible"));
            objServicio.setImagen(res.getString("imagen"));

            //  Convertir barberos texto → lista
            String barberosTexto = res.getString("barberos");
            if (barberosTexto != null && !barberosTexto.isEmpty()) {
                objServicio.setBarberosAsignados(List.of(barberosTexto.split(",")));
            } else {
                objServicio.setBarberosAsignados(new LinkedList<>());
            }

            objServicio.setObjCategoria(
                new CategoriaEntity(
                    res.getInt("idCategoria"),
                    res.getString("nombreCategoria")
                )
            );
        }

        sentencia.close();
        conexionABaseDeDatos.desconectar();

    } catch (SQLException e) {
        System.out.println("Error en la consulta: " + e.getMessage());
    }

    return objServicio == null ? Optional.empty() : Optional.of(objServicio);
}

   public Optional<ServicioEntity> update(Integer idServicio, ServicioEntity objServicio) {
    System.out.println("Actualizando servicio en base de datos");
    ServicioEntity objServicioActualizado = null;

    conexionABaseDeDatos.conectar();
    int resultado = -1;

    try {
        String consulta = "UPDATE servicios SET nombre=?, descripcion=?, precio=?, tiempo_duracion=?, disponible=?, idCategoria=?, imagen=?, barberos=? WHERE id=?";
        PreparedStatement sentencia = conexionABaseDeDatos.getConnection().prepareStatement(consulta);

        sentencia.setString(1, objServicio.getNombre());
        sentencia.setString(2, objServicio.getDescripcion());
        sentencia.setDouble(3, objServicio.getPrecio());
        sentencia.setInt(4, objServicio.getTiempoDuracion());
        sentencia.setBoolean(5, objServicio.getDisponible());
        sentencia.setInt(6, objServicio.getObjCategoria().getId());

        //  Guardar solo nombre de la imagen o ruta
        sentencia.setString(7, objServicio.getImagen());

        //  Convertir la lista de barberos a una cadena
        String barberosTexto = (objServicio.getBarberosAsignados() != null && !objServicio.getBarberosAsignados().isEmpty())
                ? String.join(",", objServicio.getBarberosAsignados())
                : null;
        sentencia.setString(8, barberosTexto);

        sentencia.setInt(9, idServicio);

        resultado = sentencia.executeUpdate();
        sentencia.close();
        conexionABaseDeDatos.desconectar();

    } catch (SQLException e) {
        System.out.println("Error en la actualización: " + e.getMessage());
    }

    if (resultado == 1) {
        objServicioActualizado = this.findById(idServicio).get(); //  Lo recargamos desde la BD
    }

    return objServicioActualizado == null ? Optional.empty() : Optional.of(objServicioActualizado);
}

    public boolean delete(Integer idServicio) {
        System.out.println("eliminar servicio de base de datos");
        conexionABaseDeDatos.conectar();
        int resultado = -1;
        try {
            PreparedStatement sentencia = null;
            String consulta = "delete from servicios where servicios.id=?";
            sentencia = conexionABaseDeDatos.getConnection().prepareStatement(consulta);
            sentencia.setInt(1, idServicio);
            resultado = sentencia.executeUpdate();
            sentencia.close();
            conexionABaseDeDatos.desconectar();

        } catch (SQLException e) {
            System.out.println("error en la eliminación: " + e.getMessage());
        }

        return resultado == 1;
    }


    public Optional<Collection<ServicioEntity>> findByCategoria(Integer idCategoria) {
    System.out.println("Consultando servicios por categoría");
    Collection<ServicioEntity> servicios = new LinkedList<>();

    conexionABaseDeDatos.conectar();
    try {
        String consulta = "SELECT s.id, s.nombre, s.descripcion, s.precio, s.tiempo_duracion, s.disponible, " +
                          "s.imagen, s.barberos, c.id AS idCategoria, c.nombreCategoria " +
                          "FROM servicios s JOIN categorias c ON s.idCategoria = c.id WHERE c.id=?";

        PreparedStatement sentencia = conexionABaseDeDatos.getConnection().prepareStatement(consulta);
        sentencia.setInt(1, idCategoria);

        ResultSet res = sentencia.executeQuery();

        while (res.next()) {
            ServicioEntity servicio = new ServicioEntity();
            servicio.setId(res.getInt("id"));
            servicio.setNombre(res.getString("nombre"));
            servicio.setDescripcion(res.getString("descripcion"));
            servicio.setPrecio(res.getDouble("precio"));
            servicio.setTiempoDuracion(res.getInt("tiempo_duracion"));
            servicio.setDisponible(res.getBoolean("disponible"));
            servicio.setImagen(res.getString("imagen"));

            String barberosTexto = res.getString("barberos");
            if (barberosTexto != null && !barberosTexto.isEmpty()) {
                servicio.setBarberosAsignados(List.of(barberosTexto.split(",")));
            } else {
                servicio.setBarberosAsignados(new LinkedList<>());
            }

            servicio.setObjCategoria(
                new CategoriaEntity(res.getInt("idCategoria"), res.getString("nombreCategoria"))
            );

            servicios.add(servicio);
        }

        sentencia.close();
        conexionABaseDeDatos.desconectar();

    } catch (SQLException e) {
        System.out.println("Error en la consulta: " + e.getMessage());
    }

    return servicios.isEmpty() ? Optional.empty() : Optional.of(servicios);
}


}
