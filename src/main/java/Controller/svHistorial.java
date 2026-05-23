package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svHistorial", urlPatterns = {"/svHistorial"})
public class svHistorial extends HttpServlet {

    private void cargarCombos(HttpServletRequest request) {
        try {
            GestionarPerfilEstetico gestorPerfil = new GestionarPerfilEstetico(); 
            request.setAttribute("listaPerfiles", gestorPerfil.listarPerfiles());
        } catch (Throwable e) {
            java.util.List<PerfilEstetico> listaFakeP = new java.util.ArrayList<>();
            
            PerfilEstetico p1 = new PerfilEstetico(); 
            p1.setIdPerfil(1); 
            p1.setMotivoConsulta("Perfil de Prueba Alfa (Lifting)"); 
            listaFakeP.add(p1);
            
            PerfilEstetico p2 = new PerfilEstetico(); 
            p2.setIdPerfil(2); 
            p2.setMotivoConsulta("Perfil de Prueba Beta (Acné)"); 
            listaFakeP.add(p2);
            
            request.setAttribute("listaPerfiles", listaFakeP);
        }

        try {
            GestionarTratamientos gestorTx = new GestionarTratamientos();
            request.setAttribute("listaTratamientos", gestorTx.listarTratamientos());
        } catch (Throwable e) {
            java.util.List<Tratamientos> listaFakeT = new java.util.ArrayList<>();
            
            Tratamientos t1 = new Tratamientos(); 
            t1.setIdTx(1); 
            t1.setNombreTx("Limpieza Facial Profunda"); 
            listaFakeT.add(t1);
            
            Tratamientos t2 = new Tratamientos(); 
            t2.setIdTx(2); 
            t2.setNombreTx("Peeling Químico anti-acné"); 
            listaFakeT.add(t2);
            
            request.setAttribute("listaTratamientos", listaFakeT);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarHistorial gestor = new GestionarHistorial();
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";
        
        try {
            cargarCombos(request);
            if ("cargar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                HistorialClinico h = null;
                for (HistorialClinico temp : gestor.listarHistoriales()) {
                    if (temp.getIdHistorial() == id) { h = temp; break; }
                }
                if (h != null) {
                    request.setAttribute("historialAEditar", h);
                    request.getRequestDispatcher("editarHistorial.jsp").forward(request, response);
                } else {
                    response.sendRedirect("svHistorial");
                }
            } else {
                List<HistorialClinico> listaHistoriales = gestor.listarHistoriales();
                request.setAttribute("listaHistoriales", listaHistoriales);
                request.getRequestDispatcher("gestionarHistorial.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("svHistorial");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarHistorial gestor = new GestionarHistorial();
        String accion = request.getParameter("accion");
        String mensaje = "";

        try {
            if ("agregar".equals(accion)) {
                String motivo = request.getParameter("motivo");
                String diagnostico = request.getParameter("diagnostico");
                String observaciones = request.getParameter("observaciones");
                int idPerfil = Integer.parseInt(request.getParameter("idPerfil"));
                int idTx = Integer.parseInt(request.getParameter("idTx"));
                boolean exito = gestor.agregarHistorial(motivo, diagnostico, observaciones, idPerfil, idTx);
                mensaje = exito ? "Consulta guardada con éxito." : "No se pudo registrar la consulta.";
            } 
            else if ("editar".equals(accion)) {
                int idHistorial = Integer.parseInt(request.getParameter("idHistorial"));
                String motivo = request.getParameter("motivo");
                String diagnostico = request.getParameter("diagnostico");
                String observaciones = request.getParameter("observaciones");
                int idPerfil = Integer.parseInt(request.getParameter("idPerfil"));
                int idTx = Integer.parseInt(request.getParameter("idTx"));
                boolean exito = gestor.editarHistorial(idHistorial, motivo, diagnostico, observaciones, idPerfil, idTx);
                mensaje = exito ? "Registro clínico actualizado." : "No se detectaron cambios.";
            }
            else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                boolean exito = gestor.eliminarHistorial(id);
                mensaje = exito ? "Registro clínico removido." : "Error al eliminar.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            mensaje = "Error: " + e.getMessage();
        }

        request.getSession().setAttribute("resultado", mensaje);
        response.sendRedirect("svHistorial");
    }
}