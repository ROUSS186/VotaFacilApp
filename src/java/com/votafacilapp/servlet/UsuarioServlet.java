package com.votafacilapp.servlet;

import com.votafacilapp.dao.UsuarioDAO;
import com.votafacilapp.modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        Usuario usuario = new Usuario();

        usuario.setNombre(request.getParameter("nombre"));
        usuario.setApellido(request.getParameter("apellido"));
        usuario.setDocumento(request.getParameter("documento"));
        usuario.setEmail(request.getParameter("email"));
        usuario.setTelefono(request.getParameter("telefono"));
        usuario.setPassword(request.getParameter("password"));
        usuario.setRolId(Integer.parseInt(request.getParameter("rol")));

        UsuarioDAO dao = new UsuarioDAO();

        boolean registrado = dao.insertar(usuario);

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Resultado</title>");
        out.println("</head>");
        out.println("<body style='font-family:Arial;text-align:center;margin-top:50px;'>");

        if (registrado) {

            out.println("<h2 style='color:green;'>Usuario registrado correctamente.</h2>");

        } else {

            out.println("<h2 style='color:red;'>No fue posible registrar el usuario.</h2>");

        }

        out.println("<br>");
        out.println("<a href='index.html'>Volver</a>");

        out.println("</body>");
        out.println("</html>");

    }

}