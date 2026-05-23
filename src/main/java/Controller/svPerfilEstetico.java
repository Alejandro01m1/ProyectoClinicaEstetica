package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "svPerfilEstetico", urlPatterns = {"/svPerfilEstetico"})
public class svPerfilEstetico extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarPerfilEstetico gestorPerfil = new GestionarPerfilEstetico();
        String idParam = request.getParameter("id");

        try {
            if (idParam != null && !idParam.trim().isEmpty()) {
                int id = Integer.parseInt(idParam);
                PerfilEstetico perfil = gestorPerfil.obtenerPerfilPorId(id);
                
                if (perfil != null) {
                    request.setAttribute("perfilEstetico", perfil);
                } else {
                    request.setAttribute("error", "El ID de expediente clínico solicitado no existe.");
                }
                request.getRequestDispatcher("buscarPerfil.jsp").forward(request, response);
                return; 
            }

            // Caso B: Carga base general del panel (Lista todo)
            GestionarPacientes gestorPacientes = new GestionarPacientes();
            GestionarTipoPiel gestorTipoPiel = new GestionarTipoPiel();

            List<PerfilEstetico> listaPerfiles = gestorPerfil.listarPerfiles();
            request.setAttribute("listaPerfiles", listaPerfiles);
            
            List<Pacientes> listaPacientes = gestorPacientes.listarPacientes();
            List<TipoPiel> listaTiposPiel = gestorTipoPiel.listarTiposPiel();
            
            request.setAttribute("listaPacientes", listaPacientes);
            request.setAttribute("listaTiposPiel", listaTiposPiel);
            
            request.getRequestDispatcher("gestionarPerfiles.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("resultado", "Error al procesar la solicitud en el sistema");
            request.getRequestDispatcher("gestionarPerfiles.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        GestionarPerfilEstetico gestor = new GestionarPerfilEstetico();
        String accion = request.getParameter("accion");
        String mensaje = "";

        try {
            if ("agregar".equals(accion)) {
                String motivo = request.getParameter("motivoConsulta");
                String zona = request.getParameter("detallesZona");
                int edad = Integer.parseInt(request.getParameter("edad"));
                String genero = request.getParameter("genero");
                String foto = request.getParameter("foto");
                int idTipoPiel = Integer.parseInt(request.getParameter("idtipoPiel"));
                int idPaciente = Integer.parseInt(request.getParameter("idpaciente"));

                if (gestor.agregarPerfil(motivo, zona, edad, genero, foto, idTipoPiel, idPaciente)) {
                    mensaje = "Perfil estético registrado correctamente";
                } else {
                    mensaje = "Error al intentar insertar el expediente clínico";
                }
            } 
            else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                if (gestor.eliminarPerfil(id)) {
                    mensaje = "Perfil estético removido correctamente del sistema";
                } else {
                    mensaje = "No se pudo eliminar el perfil seleccionado";
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            mensaje = "Error en operaciones POST: " + e.getMessage();
        }

        request.setAttribute("resultado", mensaje);
        doGet(request, response);
    }
}