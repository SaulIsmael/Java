<%-- 
    Document   : jstlCore
    Created on : 25 mar 2025, 19:13:49
    Author     : SaulMansilla
--%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSTL core</title>
    </head>
    <body>
        <h1>JSTL core</h1>
        <!-- Manipulacion de Variables -->
        <c:set var="nombre" value="Ernesto"/>
        Variable nombre: <c:out value="${nombre}"/>
        <br/>
        
        <!-- Variable con codigo HTML -->
        <c:out value="<h4>Hola</h4>" escapeXml="false" />
        
        <!-- Codigo condicional con if -->
        <c:set var="bandera" value="true"/>
        <c:if test="${bandera}">
            La bandera es verdadera
        </c:if>
        <br/>  
        
        <!-- Estructura switch con c:choose -->
        <c:if test="${param.opcion != null}">
            <c:choose>
                <c:when test="${param.opcion == 1}">
                  Opcion 1 seleccionada 
                </c:when>
                <c:when test="${param.opcion == 2}">
                  Opcion 2 seleccionada 
                </c:when>
                  <c:otherwise>
                      Opcion desconocida: ${param.opcion}
                  </c:otherwise>  
                  
            </c:choose>
        </c:if>
                      
        <!-- Iteracion de un Arreglo -->
        <%
            String[] nombres = {"Claudia", "Pedro", "Juan"};
            request.setAttribute("nombres", nombres);
        %>
        <ul>
            <c:forEach var="persona" items="${nombres}">
                <li>${persona}</li>
            </c:forEach>    
        </ul>      

        <br>
        <a href="index.jsp">Regresar al Incio</a>
                      
    </body>
</html>
