package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svEliminarPacientes", urlPatterns = {"/svEliminarPacientes"})
public class svEliminarPacientes extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarPacientes gestionar = new GestionarPacientes();

        try {
            int idpaciente = Integer.parseInt(request.getParameter("id"));

            boolean eliminado = gestionar.eliminarPaciente(idpaciente);

            if (eliminado) {
                request.setAttribute("resultado", "Paciente eliminado correctamente");
            } else {
                request.setAttribute("resultado", "No se pudo eliminar al paciente");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("resultado", "Error al eliminar paciente");
        }

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}