<%@page import="Controller.HistorialClinico"%>
<%@page import="Controller.PerfilEstetico"%>
<%@page import="Controller.Tratamientos"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>
<%
    List<HistorialClinico> listaHistorial = (List<HistorialClinico>) request.getAttribute("listaHistoriales");
    List<PerfilEstetico> listaPerfiles = (List<PerfilEstetico>) request.getAttribute("listaPerfiles");
    List<Tratamientos> listaTratamientos = (List<Tratamientos>) request.getAttribute("listaTratamientos");
    String resultado = (String) session.getAttribute("resultado");
    if (resultado != null) session.removeAttribute("resultado");
%>
<div class="container-fluid">
    <div class="row mb-4">
        <div class="col-12">
            <h2 class="titulo font-weight-bold text-dark m-0" style="font-size: 1.6rem;">
                <i class="fas fa-file-medical text-primary me-2"></i> Historial Clínico Unificado
            </h2>
            <p class="text-muted small m-0 mt-1">Gestión de consultas médicas acopladas al perfil estético del paciente.</p>
        </div>
    </div>
    <% if (resultado != null) { %>
        <div class="alert alert-info alert-dismissible fade show m-2" role="alert"><%= resultado %></div>
    <% } %>
    <div class="row g-4">
        <div class="col-xl-4 col-lg-5">
            <div class="card shadow-sm border-0 bg-white">
                <div class="card-header bg-primary text-white py-3 border-0">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-notes-medical me-2"></i> Nueva Consulta</h5>
                </div>
                <div class="card-body p-4">
                    <form action="svHistorial" method="POST">
                        <input type="hidden" name="accion" value="agregar">
                        
                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Perfil Clínico del Paciente</label>
                            <select name="idPerfil" class="form-select bg-light" required>
                                <option value="">-- Seleccione un Perfil --</option>
                                <% if (listaPerfiles != null) { 
                                    for (PerfilEstetico pe : listaPerfiles) { %>
                                        <option value="<%= pe.getIdPerfil() %>">
                                            ID Perfil: <%= pe.getIdPerfil() %> - <%= pe.getMotivoConsulta() %>
                                        </option>
                                <%  } 
                                } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Tratamiento Realizado</label>
                            <select name="idTx" class="form-select bg-light" required>
                                <option value="">-- Seleccione Tratamiento --</option>
                                <% if (listaTratamientos != null) { 
                                    for (Tratamientos tx : listaTratamientos) { %>
                                        <option value="<%= tx.getIdTx() %>"><%= tx.getNombreTx() %></option>
                                <%  } 
                                } %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Motivo del Historial</label>
                            <input type="text" name="motivo" class="form-control bg-light" required placeholder="Ej: Control evolutivo">
                        </div>

                        <div class="mb-3">
                            <label class="form-label small fw-bold text-secondary">Diagnóstico Clínico</label>
                            <textarea name="diagnostico" class="form-control bg-light" rows="2" required placeholder="Estado actual de la piel..."></textarea>
                        </div>

                        <div class="mb-4">
                            <label class="form-label small fw-bold text-secondary">Observaciones</label>
                            <textarea name="observaciones" class="form-control bg-light" rows="2" placeholder="Recomendaciones post-sesión..."></textarea>
                        </div>

                        <button type="submit" class="btn btn-dark w-100 py-2 fw-bold">Guardar Registro</button>
                    </form>
                </div>
            </div>
        </div>

        <div class="col-xl-8 col-lg-7">
            <div class="card shadow-sm border-0 bg-white">
                <div class="card-header bg-dark text-white py-3 border-0">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-folder-open me-2"></i> Historiales Registrados</h5>
                </div>
                <div class="card-body p-0">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light text-secondary text-uppercase fs-7">
                            <tr>
                                <th class="ps-4">ID</th>
                                <th>Paciente</th>
                                <th>Tratamiento</th>
                                <th class="text-center pe-4" style="width: 180px;">Acciones</th>
                            </tr>
                        </thead>
                        <tbody class="fs-6">
                            <% if (listaHistorial != null && !listaHistorial.isEmpty()) { 
                                for (HistorialClinico h : listaHistorial) { %>
                                    <tr>
                                        <td class="ps-4 text-primary fw-bold">#<%= h.getIdHistorial() %></td>
                                        <td>
                                            <b><%= (h.getNombrePaciente() != null) ? h.getNombrePaciente() : "Perfil Asociado" %></b>
                                            <br><small class="text-muted">ID Perfil: <%= h.getIdPerfil() %></small>
                                        </td>
                                        <td>
                                            <b><%= (h.getNombreTratamiento() != null) ? h.getNombreTratamiento() : "Tratamiento" %></b>
                                            <br><small class="text-muted"><%= h.getMotivo() %></small>
                                        </td>
                                        <td class="text-center pe-4">
                                            <div class="d-flex justify-content-center align-items-center">
                                                <a href="svHistorial?accion=cargar&id=<%= h.getIdHistorial() %>" class="btn btn-outline-warning btn-sm me-2 px-2">
                                                    <i class="fas fa-edit me-1"></i>Editar
                                                </a>
                                                <form action="svHistorial" method="POST" class="m-0" onsubmit="return confirm('¿Eliminar este registro?')">
                                                    <input type="hidden" name="accion" value="eliminar">
                                                    <input type="hidden" name="id" value="<%= h.getIdHistorial() %>">
                                                    <button type="submit" class="btn btn-outline-danger btn-sm px-2">
                                                        <i class="fas fa-trash-alt"></i>
                                                    </button>
                                                </form>
                                            </div>
                                        </td>
                                    </tr>
                            <%  } 
                            } else { %>
                                <tr><td colspan="4" class="text-center py-5 text-muted">No hay registros clínicos en la base de datos.</td></tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
<jsp:include page="footer.jsp"/>