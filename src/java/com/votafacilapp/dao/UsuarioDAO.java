package com.votafacilapp.dao;

import com.votafacilapp.conexion.Conexion;
import com.votafacilapp.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    
    public boolean insertar(Usuario usuario) {

        Connection conexion = null;
        PreparedStatement ps = null;

        String sql = "INSERT INTO usuario "
                + "(Nombre, Apellido, Documento, Email, telefono, Password, ROL_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            conexion = Conexion.conectar();

            ps = conexion.prepareStatement(sql);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getDocumento());
            ps.setString(4, usuario.getEmail());
            ps.setString(5, usuario.getTelefono());
            ps.setString(6, usuario.getPassword());
            ps.setInt(7, usuario.getRolId());

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        } finally {

            try {

                if (ps != null) {
                    ps.close();
                }

                if (conexion != null) {
                    conexion.close();
                }

            } catch (SQLException e) {

                e.printStackTrace();

            }

        }

    }

    // Listar usuarios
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

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return lista;

    }

    // Buscar usuario por ID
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

            e.printStackTrace();

        }

        return usuario;

    }

    // Actualizar usuario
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

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        }

    }

    // Eliminar usuario
    public boolean eliminar(int idUsuario) {

        String sql = "DELETE FROM usuario WHERE id_Usuario = ?";

        try (
                Connection conexion = Conexion.conectar();
                PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        }

    }

}