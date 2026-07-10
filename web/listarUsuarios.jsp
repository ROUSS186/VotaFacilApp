<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.votafacilapp.modelo.Usuario"%>

<!DOCTYPE html>
<html lang="es">
<head>

<meta charset="UTF-8">

<title>Usuarios Registrados</title>

<link rel="stylesheet" href="css/estilos.css">

<style>

table{

width:95%;

margin:auto;

border-collapse:collapse;

background:white;

}

th{

background:#D62828;

color:white;

padding:12px;

}

td{

padding:10px;

text-align:center;

border:1px solid #ddd;

}

h1{

text-align:center;

color:white;

margin-top:30px;

}

a{

text-decoration:none;

font-weight:bold;

}

.editar{

color:blue;

}

.eliminar{

color:red;

}

.volver{

display:block;

width:220px;

margin:25px auto;

padding:12px;

background:#D62828;

color:white;

text-align:center;

border-radius:8px;

}

</style>

</head>

<body>

<h1>Usuarios Registrados</h1>

<table>

<tr>

<th>ID</th>

<th>Nombre</th>

<th>Apellido</th>

<th>Documento</th>

<th>Correo</th>

<th>Teléfono</th>

<th>Rol</th>

<th>Editar</th>

<th>Eliminar</th>

</tr>

<%

List<Usuario> lista = (List<Usuario>) request.getAttribute("listaUsuarios");

if(lista != null){

for(Usuario usuario : lista){

%>

<tr>

<td><%= usuario.getIdUsuario() %></td>

<td><%= usuario.getNombre() %></td>

<td><%= usuario.getApellido() %></td>

<td><%= usuario.getDocumento() %></td>

<td><%= usuario.getEmail() %></td>

<td><%= usuario.getTelefono() %></td>

<td>
<%= (usuario.getRolId() == 1) ? "Administrador" : "Residente" %>
</td>

<td>

<a href="#" class="editar">Editar</a>

</td>

<td>

<a href="EliminarUsuarioServlet?id=<%= usuario.getIdUsuario()%>"
   class="eliminar"
   onclick="return confirm('¿Desea eliminar este usuario?');">

Eliminar

</a>

</td>

</tr>

<%

}

}

%>

</table>

<a href="index.html" class="volver">

Volver al Registro

</a>

</body>

</html>