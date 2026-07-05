package com.votafacilapp.principal;

import com.votafacilapp.dao.UsuarioDAO;
import com.votafacilapp.modelo.Usuario;

import java.util.List;

public class PruebaUsuario {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        System.out.println("====================================");
        System.out.println("PRUEBA DEL CRUD - MÓDULO USUARIOS");
        System.out.println("====================================");

        // ==========================
        // INSERTAR
        // ==========================
        Usuario usuario = new Usuario();

        usuario.setNombre("Rosmery");
        usuario.setApellido("Santana");
        usuario.setDocumento("123456789");
        usuario.setEmail("rosmery@gmail.com");
        usuario.setTelefono("3001234567");
        usuario.setPassword("12345");
        usuario.setRolId(1);

        boolean registrado = usuarioDAO.insertar(usuario);

        if (registrado) {
            System.out.println("✔ Usuario registrado correctamente.");
        } else {
            System.out.println("✘ Error al registrar usuario.");
        }

        // ==========================
        // LISTAR
        // ==========================

        System.out.println("\nLISTA DE USUARIOS");

        List<Usuario> lista = usuarioDAO.listar();

        for (Usuario u : lista) {
            System.out.println(u);
        }

        // ==========================
        // BUSCAR POR ID
        // ==========================

        System.out.println("\nBUSCAR USUARIO ID = 1");

        Usuario buscado = usuarioDAO.buscarPorId(1);

        if (buscado != null) {
            System.out.println(buscado);
        } else {
            System.out.println("Usuario no encontrado.");
        }

        // ==========================
        // ACTUALIZAR
        // ==========================

        if (buscado != null) {

            buscado.setTelefono("3111111111");

            if (usuarioDAO.actualizar(buscado)) {
                System.out.println("\n✔ Usuario actualizado.");
            } else {
                System.out.println("\n✘ No fue posible actualizar.");
            }

        }

        // ==========================
        // ELIMINAR
        // ==========================

        if (usuarioDAO.eliminar(2)) {
            System.out.println("\n✔ Usuario con ID 2 eliminado.");
        } else {
            System.out.println("\nNo se eliminó ningún usuario (ID 2).");
        }

        System.out.println("\n========== FIN DE LA PRUEBA ==========");

    }

}