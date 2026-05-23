package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svVerPacientes", urlPatterns = {"/svVerPacientes"})
public class svVerPacientes extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarPacientes gestionar = new GestionarPacientes();

        try {
            List<Pacientes> listaPacientes = gestionar.listarPacientes();
            
            request.setAttribute("listaPacientes", listaPacientes);
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("resultado", "Error al cargar la lista de pacientes");
        }

        request.getRequestDispatcher("verPacientes.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}