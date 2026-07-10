package com.votafacilapp.servlet;

import com.votafacilapp.dao.UsuarioDAO;
import com.votafacilapp.modelo.Usuario;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/ListarUsuariosServlet")
public class ListarUsuariosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        UsuarioDAO dao = new UsuarioDAO();

        List<Usuario> listaUsuarios = dao.listar();

        request.setAttribute("listaUsuarios", listaUsuarios);

        request.getRequestDispatcher("listarUsuarios.jsp")
               .forward(request, response);

    }

}