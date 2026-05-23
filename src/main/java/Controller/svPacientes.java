package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svPacientes", urlPatterns = {"/svPacientes"})
public class svPacientes extends HttpServlet {

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
    GestionarPacientes gestor = new GestionarPacientes();
    String accion = request.getParameter("accion");
    
    if (accion == null) {
        accion = "listar";
    }
    
    try {
        switch (accion) {
            case "cargar":
                int id = Integer.parseInt(request.getParameter("id"));
                Pacientes pac = gestor.obtenerPacientePorId(id);
                
                if (pac != null) {
                    request.setAttribute("pacienteAEditar", pac);
                    request.getRequestDispatcher("editarPaciente.jsp").forward(request, response);
                } else {
                    response.sendRedirect("svPacientes");
                }
                break;
                
            case "listar":
            default:
                List<Pacientes> listaPacientes = gestor.listarPacientes();
                request.setAttribute("listaPacientes", listaPacientes);
                request.getRequestDispatcher("gestionarPacientes.jsp").forward(request, response);
                break;
        }
    } catch (Exception e) {
        e.printStackTrace();
        request.setAttribute("resultado", "Error en el sistema de pacientes: " + e.getMessage());
        request.getRequestDispatcher("gestionarPacientes.jsp").forward(request, response);
    }
}

   @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
    GestionarPacientes gestor = new GestionarPacientes();
    String accion = request.getParameter("accion");
    String mensaje = "";

    try {
        if ("agregar".equals(accion)) {
            String cedula = request.getParameter("cedula");
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String telefono = request.getParameter("telefono");
            String direccion = request.getParameter("direccion"); 

            boolean exito = gestor.agregarPaciente(cedula, nombres, apellidos, telefono, direccion);
            mensaje = exito ? "Paciente registrado correctamente." : "No se pudo registrar al paciente.";
        } 
        
        // 2. EDICIÓN
        else if ("editar".equals(accion)) {
            int idPaciente = Integer.parseInt(request.getParameter("idPaciente")); // Captura el ID oculto
            String cedula = request.getParameter("cedula");
            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String telefono = request.getParameter("telefono");
            String direccion = request.getParameter("direccion");

            boolean exito = gestor.editarPaciente(idPaciente, cedula, nombres, apellidos, telefono, direccion);
            mensaje = exito ? "Datos del paciente actualizados con éxito." : "No se realizaron cambios en el paciente.";
        }
        
        // 3. ELIMINAR
        else if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean exito = gestor.eliminarPaciente(id);
            mensaje = exito ? "El paciente ha sido removido del sistema." : "Error al eliminar el paciente.";
        }
        
    } catch (Exception e) {
        e.printStackTrace();
        mensaje = "Error en el controlador de pacientes: " + e.getMessage();
    }


    request.getSession().setAttribute("resultado", mensaje);
    response.sendRedirect("svPacientes");
}
}