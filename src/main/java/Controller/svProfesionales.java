package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svProfesionales", urlPatterns = {"/svProfesionales"})
public class svProfesionales extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarProfesionales gestor = new GestionarProfesionales();
        try {
            List<Profesionales> listaProfesionales = gestor.listarProfesionales();
            request.setAttribute("listaProfesionales", listaProfesionales);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("resultado", "Error al cargar la lista de profesionales");
        }
        request.getRequestDispatcher("gestionarProfesionales.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarProfesionales gestor = new GestionarProfesionales();
        String accion = request.getParameter("accion");
        String mensaje = "";

        try {
            if ("agregar".equals(accion)) {
                String nombre = request.getParameter("nombreProfesional");
                String apellido = request.getParameter("apellidoProfesional");
                String telefono = request.getParameter("telefonoProfesional");
                String correo = request.getParameter("correoProfesional");
                String cedula = request.getParameter("cedulaProfesional");
                String tipo = request.getParameter("tipoProfesional"); // Debe capturar 'Medico' o 'estetico'

                if (gestor.agregarProfesional(nombre, apellido, telefono, correo, cedula, tipo)) {
                    mensaje = "Profesional registrado con éxito";
                } else {
                    mensaje = "No se pudo registrar al profesional";
                }
            } 
            else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                if (gestor.eliminarProfesional(id)) {
                    mensaje = "Profesional eliminado correctamente";
                } else {
                    mensaje = "No se pudo eliminar al profesional";
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            mensaje = "Error al procesar la solicitud: " + e.getMessage();
        }

        request.setAttribute("resultado", mensaje);
        doGet(request, response);
    }
}