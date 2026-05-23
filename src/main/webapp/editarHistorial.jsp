<%@page import="Controller.HistorialClinico"%>
<%@page import="Controller.PerfilEstetico"%>
<%@page import="Controller.Tratamientos"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>
<%
    HistorialClinico h = (HistorialClinico) request.getAttribute("historialAEditar");
    List<PerfilEstetico> listaPerfiles = (List<PerfilEstetico>) request.getAttribute("listaPerfiles");
    List<Tratamientos> listaTratamientos = (List<Tratamientos>) request.getAttribute("listaTratamientos");
    if (h == null) {
        response.sendRedirect("svHistorial");
        return;
    }
%>
<div class="container-fluid">
    <div class="row mb-4">
        <div class="col-xl-6 offset-xl-3 col-lg-8 offset-lg-2 col-12">
            <h2 class="titulo font-weight-bold text-dark m-0" style="font-size: 1.6rem;">
                <i class="fas fa-edit text-warning me-2"></i> Modificar Consulta Médica
            </h2>
            <p class="text-muted small m-0 mt-1">Editando la consulta del historial clínico #<%= h.getIdHistorial() %>.</p>
        </div>
    </div>
    <div class="row">
        <div class="col-xl-6 offset-xl-3 col-lg-8 offset-lg-2 col-12">
            <div class="card shadow-sm border-0 bg-white">
                <div class="card-header bg-warning text-dark py-3 border-0">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-notes-medical me-2"></i> Actualizar Formulario</h5>
                </div>
                <div class="card-body p-4">
                    <form action="svHistorial" method="POST">
                        <input type="hidden" name="accion" value="editar">
                        <input type="hidden" name="idHistorial" value="<%= h.getIdHistorial() %>">

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Perfil del Paciente</label>
                            <select name="idPerfil" class="form-select" required>
                                <% if (listaPerfiles != null) { 
                                    for (PerfilEstetico pe : listaPerfiles) { %>
                                        <option value="<%= pe.getIdPerfil() %>" <%= pe.getIdPerfil() == h.getIdPerfil() ? "selected" : "" %>>
                                            ID Perfil: <%= pe.getIdPerfil() %> - <%= pe.getMotivoConsulta() %>
                                        </option>
                                <%  } 
                                } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Tratamiento Realizado</label>
                            <select name="idTx" class="form-select" required>
                                <% if (listaTratamientos != null) { 
                                    for (Tratamientos tx : listaTratamientos) { %>
                                        <option value="<%= tx.getIdTx() %>" <%= tx.getIdTx() == h.getIdTx() ? "selected" : "" %>>
                                            <%= tx.getNombreTx() %>
                                        </option>
                                <%  } 
                                } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Motivo de la Consulta</label>
                            <input type="text" name="motivo" class="form-control" value="<%= h.getMotivo() %>" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Diagnóstico</label>
                            <textarea name="diagnostico" class="form-control" rows="3" required><%= h.getDiagnostico() %></textarea>
                        </div>

                        <div class="mb-4">
                            <label class="form-label small fw-bold text-secondary">Observaciones</label>
                            <textarea name="observaciones" class="form-control" rows="3"><%= h.getObservaciones() %></textarea>
                        </div>

                        <div class="row g-2">
                            <div class="col-sm-6">
                                <button type="submit" class="btn btn-dark w-100 py-2 fw-bold">Guardar Cambios</button>
                            </div>
                            <div class="col-sm-6">
                                <a href="svHistorial" class="btn btn-light border w-100 py-2 text-secondary">Cancelar</a>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
<jsp:include page="footer.jsp"/>