<%-- 
    Document   : index
    Created on : 24 mar 2025, 20:13:13
    Author     : SaulMansilla
--%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Ejemplo de Inclusion Dinamica</title>
    </head>
    <body>
        <h1>Ejemplo de Inclusion Dinamica</h1>
        <br/>
        <!-- Inclusion de un recurso publico -->
        <jsp:include page="paginas/recursoPublico.jsp"/>
        <br/>
        <!-- Inclusion de un recurso privado con parametros-->
        <jsp:include page="WEB-INF/recursoPrivado.jsp">
            <jsp:param name="colorFondo" value="blue"/>
        </jsp:include>
        
    </body>
</html>
