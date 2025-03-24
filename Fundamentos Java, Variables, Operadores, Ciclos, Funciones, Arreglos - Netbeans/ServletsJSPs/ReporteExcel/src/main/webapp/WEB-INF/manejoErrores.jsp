<%-- 
    Document   : manejoErrores
    Created on : 24 mar 2025, 15:10:08
    Author     : SaulMansilla
--%>


<%@page isErrorPage="true" %>
<%@page import="java.io.*" %>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Manejo de Errores</title>
    </head>
    <body>
        <h1>Manejo de Errores</h1>
        <p>Ocurrio una execepcion: <%= exception.getMessage()%></p>
        <textarea cols="30" rows="5">
            <% exception.printStackTrace(new PrintWriter(out)); %>
        </textarea>
    </body>
</html>
