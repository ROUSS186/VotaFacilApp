package com.votafacilapp.dao;

import com.votafacilapp.conexion.Conexion;
import com.votafacilapp.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de gestionar las operaciones CRUD (Crear, Consultar,
 * Actualizar y Eliminar) sobre la tabla Usuario de la base de datos.
 *
 * Proyecto: VotaFacilApp
 *
 * @author Rosmery Santana
 */
public class UsuarioDAO {

    /**
     * Inserta un nuevo usuario en la base de datos.
     *
     * @param usuario Objeto Usuario con la información a registrar.
     * @return true si el registro fue exitoso; false en caso contrario.
     */
    public boolean insertar(Usuario usuario) {

        String sql = "INSERT INTO usuario "
                + "(Nombre, Apellido, Documento, Email, telefono, Password, ROL_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            // Asignación de parámetros
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getDocumento());
            ps.setString(4, usuario.getEmail());
            ps.setString(5, usuario.getTelefono());
            ps.setString(6, usuario.getPassword());
            ps.setInt(7, usuario.getRolId());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario registrado correctamente.");
            }

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al registrar el usuario.");
            e.printStackTrace();
            return false;

        }

    }

    /**
     * Obtiene la lista completa de usuarios registrados.
     *
     * @return Lista de objetos Usuario.
     */
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuario";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(rs.getInt("id_Usuario"));
                usuario.setNombre(rs.getString("Nombre"));
                usuario.setApellido(rs.getString("Apellido"));
                usuario.setDocumento(rs.getString("Documento"));
                usuario.setEmail(rs.getString("Email"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setPassword(rs.getString("Password"));
                usuario.setRolId(rs.getInt("ROL_id"));

                lista.add(usuario);

            }

            System.out.println("Consulta de usuarios realizada correctamente.");

        } catch (SQLException e) {

            System.out.println("Error al consultar los usuarios.");
            e.printStackTrace();

        }

        return lista;

    }

    /**
     * Busca un usuario por su identificador.
     *
     * @param idUsuario Identificador del usuario.
     * @return Objeto Usuario si existe; null en caso contrario.
     */
    public Usuario buscarPorId(int idUsuario) {

        Usuario usuario = null;

        String sql = "SELECT * FROM usuario WHERE id_Usuario = ?";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    usuario = new Usuario();

                    usuario.setIdUsuario(rs.getInt("id_Usuario"));
                    usuario.setNombre(rs.getString("Nombre"));
                    usuario.setApellido(rs.getString("Apellido"));
                    usuario.setDocumento(rs.getString("Documento"));
                    usuario.setEmail(rs.getString("Email"));
                    usuario.setTelefono(rs.getString("telefono"));
                    usuario.setPassword(rs.getString("Password"));
                    usuario.setRolId(rs.getInt("ROL_id"));

                }

            }

        } catch (SQLException e) {

            System.out.println("Error al buscar el usuario.");
            e.printStackTrace();

        }

        return usuario;

    }

    /**
     * Actualiza la información de un usuario existente.
     *
     * @param usuario Objeto Usuario con la información actualizada.
     * @return true si la actualización fue exitosa; false en caso contrario.
     */
    public boolean actualizar(Usuario usuario) {

        String sql = "UPDATE usuario SET "
                + "Nombre = ?, "
                + "Apellido = ?, "
                + "Documento = ?, "
                + "Email = ?, "
                + "telefono = ?, "
                + "Password = ?, "
                + "ROL_id = ? "
                + "WHERE id_Usuario = ?";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getDocumento());
            ps.setString(4, usuario.getEmail());
            ps.setString(5, usuario.getTelefono());
            ps.setString(6, usuario.getPassword());
            ps.setInt(7, usuario.getRolId());
            ps.setInt(8, usuario.getIdUsuario());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario actualizado correctamente.");
            }

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al actualizar el usuario.");
            e.printStackTrace();
            return false;

        }

    }

    /**
     * Elimina un usuario de la base de datos.
     *
     * @param idUsuario Identificador del usuario.
     * @return true si el usuario fue eliminado; false en caso contrario.
     */
    public boolean eliminar(int idUsuario) {

        String sql = "DELETE FROM usuario WHERE id_Usuario = ?";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario eliminado correctamente.");
            }

            return filas > 0;

        } catch (SQLException e) {

            System.out.println("Error al eliminar el usuario.");
            e.printStackTrace();
            return false;

        }

    }

}