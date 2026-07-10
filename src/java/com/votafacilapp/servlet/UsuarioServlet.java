package com.votafacilapp.servlet;

import com.votafacilapp.dao.UsuarioDAO;
import com.votafacilapp.modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet encargado del registro de usuarios.
 *
 * @author Rosmery Santana
 */
@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Configurar la respuesta
        response.setContentType("text/html;charset=UTF-8");

        try {

            // Crear objeto Usuario
            Usuario usuario = new Usuario();

            // Obtener datos del formulario
            usuario.setNombre(request.getParameter("nombre"));
            usuario.setApellido(request.getParameter("apellido"));
            usuario.setDocumento(request.getParameter("documento"));
            usuario.setEmail(request.getParameter("email"));
            usuario.setTelefono(request.getParameter("telefono"));
            usuario.setPassword(request.getParameter("password"));
            usuario.setRolId(Integer.parseInt(request.getParameter("rol")));

            // Guardar usuario
            UsuarioDAO dao = new UsuarioDAO();

            boolean registrado = dao.insertar(usuario);

            if (registrado) {

                // Redireccionar a la lista de usuarios
                response.sendRedirect("ListarUsuariosServlet");

            } else {

                response.getWriter().println(
                        "<h2>No fue posible registrar el usuario.</h2>");

            }

        } catch (NumberFormatException e) {

            response.getWriter().println(
                    "<h2>Error: El rol debe ser un número válido.</h2>");

        } catch (Exception e) {

            response.getWriter().println(
                    "<h2>Error al registrar el usuario.</h2>");

            e.printStackTrace();

        }

    }

}