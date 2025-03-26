package controlador;

import jakarta.servlet.ServletContext;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Rectangulo;

@WebServlet(name = "ServletControlador", urlPatterns = {"/ServletControlador"})
public class ServletControlador extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Procesamos parámetros
        String accion = request.getParameter("accion");

        // 2. Creamos los JavaBeans (clases de Modelo)
        Rectangulo rectanguloRequest = new Rectangulo(1, 2);
        Rectangulo rectanguloSession = new Rectangulo(3, 4);
        Rectangulo rectanguloApplication = new Rectangulo(5, 6);

        // 3. Agregamos el JavaBean a algún alcance (request, session, application)
        if ("agregarVariables".equals(accion)) {
            request.setAttribute("rectanguloRequest", rectanguloRequest);

            HttpSession sesion = request.getSession();
            sesion.setAttribute("rectanguloSession", rectanguloSession);

            ServletContext application = this.getServletContext();
            application.setAttribute("rectanguloApplication", rectanguloApplication);

            request.setAttribute("mensaje", "Las variables fueron agregadas");
            request.getRequestDispatcher("index.jsp").forward(request, response);

        } else if ("listarVariables".equals(accion)) {
            request.getRequestDispatcher("WEB-INF/alcanceVariables.jsp").forward(request, response);

        } else {
            request.setAttribute("mensaje", "Acción no proporcionada o desconocida");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
