package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svTipoPiel", urlPatterns = {"/svTipoPiel"})
public class svTipoPiel extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarTipoPiel gestionar = new GestionarTipoPiel();
        try {
            List<TipoPiel> listaTipos = gestionar.listarTiposPiel();
            request.setAttribute("listaTipos", listaTipos);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("resultado", "Error al cargar los tipos de piel");
        }
        request.getRequestDispatcher("gestionarTipoPiel.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarTipoPiel gestionar = new GestionarTipoPiel();
        String accion = request.getParameter("accion");
        String mensaje = "";

        try {
            if ("agregar".equals(accion)) {
                String nombre = request.getParameter("nombre");
                if (gestionar.agregarTipoPiel(nombre)) {
                    mensaje = "Tipo de piel agregado con éxito";
                }
            } 
            else if ("editar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("idtipoPiel"));
                String nombre = request.getParameter("nombre");
                if (gestionar.modificarTipoPiel(id, nombre)) {
                    mensaje = "Tipo de piel actualizado con éxito";
                }
            } 
            else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                if (gestionar.eliminarTipoPiel(id)) {
                    mensaje = "Tipo de piel eliminado con éxito";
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