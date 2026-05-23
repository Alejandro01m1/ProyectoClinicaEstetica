package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svTratamientos", urlPatterns = {"/svTratamientos"})
public class svTratamientos extends HttpServlet {

    private void cargarProfesionales(HttpServletRequest request) {
        java.util.List<String[]> listaFake = new java.util.ArrayList<>();
        listaFake.add(new String[]{"1", "Dr. Camilo Rincón (Médico)"});
        listaFake.add(new String[]{"2", "Dra. Laura Erazo (Estético)"});
        
        request.setAttribute("listaProfesionalesFake", listaFake);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarTratamientos gestor = new GestionarTratamientos();
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        try {
            cargarProfesionales(request);
            
            if ("cargar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Tratamientos t = null;
                
                for (Tratamientos temp : gestor.listarTratamientos()) {
                    if (temp.getIdTx() == id) { 
                        t = temp; 
                        break; 
                    }
                }
                if (t != null) {
                    request.setAttribute("tratamientoAEditar", t);
                    request.getRequestDispatcher("editarTratamiento.jsp").forward(request, response);
                } else {
                    response.sendRedirect("svTratamientos");
                }
            } else {
                List<Tratamientos> lista = gestor.listarTratamientos();
                request.setAttribute("listaTratamientos", lista);
                request.getRequestDispatcher("gestionarTratamientos.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("svTratamientos");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarTratamientos gestor = new GestionarTratamientos();
        String accion = request.getParameter("accion");
        String mensaje = "";

        try {
            if ("agregar".equals(accion)) {
                String nombre = request.getParameter("nombreTx");
                double precio = Double.parseDouble(request.getParameter("precio"));
                String descripcion = request.getParameter("descripcionTx");
                int idProfesional = Integer.parseInt(request.getParameter("idProfesional"));

                boolean exito = gestor.agregarTratamiento(nombre, precio, descripcion, idProfesional);
                mensaje = exito ? "Tratamiento registrado exitosamente." : "No se pudo registrar el tratamiento.";
            }
            else if ("editar".equals(accion)) {
                int idTx = Integer.parseInt(request.getParameter("idTx"));
                String nombre = request.getParameter("nombreTx");
                double precio = Double.parseDouble(request.getParameter("precio"));
                String descripcion = request.getParameter("descripcionTx");
                int idProfesional = Integer.parseInt(request.getParameter("idProfesional"));

                boolean exito = gestor.editarTratamiento(idTx, nombre, precio, descripcion, idProfesional);
                mensaje = exito ? "Tratamiento actualizado correctamente." : "No se realizaron cambios.";
            }
            else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                boolean exito = gestor.eliminarTratamiento(id);
                mensaje = exito ? "Tratamiento eliminado correctamente." : "Error al eliminar.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            mensaje = "Error en Tratamientos: " + e.getMessage();
        }

        request.getSession().setAttribute("resultado", mensaje);
        response.sendRedirect("svTratamientos");
    }
}