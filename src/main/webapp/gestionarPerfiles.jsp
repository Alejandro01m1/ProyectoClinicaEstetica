<%@page import="Controller.GestionarPerfilEstetico"%>
<%@page import="Controller.PerfilEstetico"%>
<%@page import="Controller.Pacientes"%>
<%@page import="Controller.TipoPiel"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>

<%
    List<PerfilEstetico> listaPerfiles = (List<PerfilEstetico>) request.getAttribute("listaPerfiles");
    List<Pacientes> listaPacientes = (List<Pacientes>) request.getAttribute("listaPacientes");
    List<TipoPiel> listaTiposPiel = (List<TipoPiel>) request.getAttribute("listaTiposPiel");
    String resultado = (String) request.getAttribute("resultado");
%>

<div class="container my-4">
    
    <h2 class="titulo mb-4">Gestión de Perfiles Estéticos</h2>

    <% if (resultado != null) { %>
        <div class="alert alert-info alert-dismissible fade show" role="alert">
            <%= resultado %>
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    <% } %>

    <div class="row g-4">
        
        <div class="col-lg-4">
            <div class="card shadow-sm border-0">
                <div class="card-header bg-primary text-white py-3">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-plus-circle"></i> Nuevo Perfil Clínico</h5>
                </div>
                <div class="card-body">
                    <form action="svPerfilEstetico" method="POST">
                        <input type="hidden" name="accion" value="agregar">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Motivo de Consulta</label>
                            <input type="text" name="motivoConsulta" class="form-control" placeholder="Ej: Control de Acné" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Zona a Tratar</label>
                            <input type="text" name="detallesZona" class="form-control" placeholder="Ej: Rostro Completo" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label fw-bold">Edad</label>
                                <input type="number" name="edad" class="form-control" min="0" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label fw-bold">Género</label>
                                <select name="genero" class="form-select">
                                    <option value="Femenino">Femenino</option>
                                    <option value="Masculino">Masculino</option>
                                    <option value="Otro">Otro</option>
                                </select>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Foto Registro Inicial (URL)</label>
                            <input type="text" name="foto" class="form-control" placeholder="URL de la imagen" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Evaluación Tipo de Piel</label>
                            <select name="idtipoPiel" class="form-select" required>
                                <option value="">-- Seleccione Tipo --</option>
                                <% if (listaTiposPiel != null) { 
                                    for (TipoPiel tp : listaTiposPiel) { %>
                                        <option value="<%= tp.getIdtipoPiel() %>"><%= tp.getNombre() %></option>
                                <%  } 
                                   } %>
                            </select>
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-bold">Paciente / Cliente</label>
                            <select name="idpaciente" class="form-select" required>
                                <option value="">-- Asignar Paciente --</option>
                                <% if (listaPacientes != null) { 
                                    for (Pacientes p : listaPacientes) { %>
                                        <option value="<%= p.getIdpaciente() %>">
                                            <%= p.getCedula() %> - <%= p.getNombres() %> <%= p.getApellidos() %>
                                        </option>
                                <%  } 
                                   } %>
                            </select>
                        </div>

                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-success">
                                <i class="fas fa-save"></i> Guardar Perfil
                            </button>
                            <a href="index.jsp" class="btn btn-light border">Cancelar</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <div class="col-lg-8">
            <div class="card shadow-sm border-0">
                <div class="card-header bg-dark text-white py-3">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-list"></i> Historial de Expedientes Estéticos</h5>
                </div>
                <div class="card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle mb-0">
                            <thead class="table-light">
                                <tr>
                                    <th class="ps-3">ID</th>
                                    <th>Paciente</th>
                                    <th>Motivo Consulta</th>
                                    <th>Zona</th>
                                    <th>Edad/Género</th>
                                    <th>Tipo Piel</th>
                                    <th class="text-center">Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% if (listaPerfiles != null && !listaPerfiles.isEmpty()) {
                                    for (PerfilEstetico pe : listaPerfiles) { %>
                                        <tr>
                                            <td class="ps-3 fw-bold"><%= pe.getIdPerfil() %></td>
                                            <td><%= pe.getPaciente().getNombres() %> <%= pe.getPaciente().getApellidos() %></td>
                                            <td><span class="badge bg-info text-dark"><%= pe.getMotivoConsulta() %></span></td>
                                            <td><%= pe.getDetallesZona() %></td>
                                            <td><%= pe.getEdad() %> años (<%= pe.getGenero() %>)</td>
                                            <td><span class="badge bg-secondary"><%= pe.getTipoPiel().getNombre() %></span></td>
                                            <td class="text-center pe-3">
                                                <div class="btn-group" role="group">
                                                    <a href="svPerfilEstetico?id=<%= pe.getIdPerfil() %>" class="btn btn-info btn-sm text-white" title="Ver Detalles">
                                                        <i class="fas fa-eye"></i>
                                                    </a>
                                                    
                                                    <form action="svPerfilEstetico" method="POST" style="display:inline;" onsubmit="return confirm('¿Eliminar ficha clínica?')">
                                                        <input type="hidden" name="accion" value="eliminar">
                                                        <input type="hidden" name="id" value="<%= pe.getIdPerfil() %>">
                                                        <button type="submit" class="btn btn-danger btn-sm">
                                                            <i class="fas fa-trash-alt"></i>
                                                        </button>
                                                    </form>
                                                </div>
                                            </td>
                                        </tr>
                                    <% } 
                                } else { %>
                                    <tr>
                                        <td colspan="7" class="text-center py-4 text-muted">No se han registrado perfiles aún.</td>
                                    </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>

    </div>
</div>

<jsp:include page="footer.jsp"/>