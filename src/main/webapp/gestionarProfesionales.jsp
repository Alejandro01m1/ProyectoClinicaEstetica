<%@page import="Controller.Profesionales"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>

<%
    // Recuperamos la lista de profesionales y el mensaje de resultado inyectados por el servlet svProfesionales
    List<Profesionales> listaProfesionales = (List<Profesionales>) request.getAttribute("listaProfesionales");
    String resultado = (String) request.getAttribute("resultado");
%>

<div class="container my-4">
    
    <h2 class="titulo mb-4">Gestión de Personal Profesional</h2>

    <% if (resultado != null) { %>
        <div class="alert alert-info alert-dismissible fade show" role="alert">
            <%= resultado %>
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    <% } %>

    <div class="row g-4">
        
        <div class="col-lg-4">
            <div class="card shadow-sm border-0">
                <div class="card-header bg-success text-white py-3">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-user-plus"></i> Registrar Especialista</h5>
                </div>
                <div class="card-body">
                    <form action="svProfesionales" method="POST">
                        <input type="hidden" name="accion" value="agregar">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Nombres</label>
                            <input type="text" name="nombreProfesional" class="form-control" placeholder="Ej: Diana Carolina" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Apellidos</label>
                            <input type="text" name="apellidoProfesional" class="form-control" placeholder="Ej: Mendoza Ruiz" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Cédula Profesional</label>
                            <input type="text" name="cedulaProfesional" class="form-control" placeholder="Ej: 11023456" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Teléfono de Contacto</label>
                            <input type="tel" name="telefonoProfesional" class="form-control" placeholder="Ej: 3157654321" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Correo Electrónico</label>
                            <input type="email" name="correoProfesional" class="form-control" placeholder="Ej: diana@estetica.com" required>
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-bold">Tipo de Profesional</label>
                            <select name="tipoProfesional" class="form-select" required>
                                <option value="Medico">Médico Especialista</option>
                                <option value="estetico">Personal Estético / Cosmeatra</option>
                            </select>
                        </div>

                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-success">
                                <i class="fas fa-save"></i> Guardar Profesional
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
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-user-md"></i> Staff de la Clínica</h5>
                </div>
                <div class="card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle mb-0">
                            <thead class="table-light">
                                <tr>
                                    <th class="ps-3">ID</th>
                                    <th>Especialista</th>
                                    <th>Cédula</th>
                                    <th>Contacto</th>
                                    <th>Especialidad</th>
                                    <th class="text-center">Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <% if (listaProfesionales != null && !listaProfesionales.isEmpty()) {
                                    for (Profesionales prof : listaProfesionales) { %>
                                        <tr>
                                            <td class="ps-3 fw-bold"><%= prof.getIdProfesional() %></td>
                                            <td>
                                                <span class="text-dark fw-bold">
                                                    <%= prof.getNombreProfesional() %> <%= prof.getApellidoProfesional() %>
                                                </span>
                                            </td>
                                            <td><code><%= prof.getCedulaProfesional() %></code></td>
                                            <td>
                                                <small class="d-block"><i class="fas fa-phone text-muted me-1"></i> <%= prof.getTelefonoProfesional() %></small>
                                                <small class="d-block text-muted"><i class="fas fa-envelope me-1"></i> <%= prof.getCorreoProfesional() %></small>
                                            </td>
                                            <td>
                                                <% if ("Medico".equals(prof.getTipoProfesional())) { %>
                                                    <span class="badge bg-danger"><i class="fas fa-stethoscope me-1"></i> Médico</span>
                                                <% } else { %>
                                                    <span class="badge bg-warning text-dark"><i class="fas fa-sparkles me-1"></i> Estético</span>
                                                <% } %>
                                            </td>
                                            <td class="text-center pe-3">
                                                <form action="svProfesionales" method="POST" style="display:inline;" onsubmit="return confirm('¿Está seguro de eliminar a este profesional del sistema?')">
                                                    <input type="hidden" name="accion" value="eliminar">
                                                    <input type="hidden" name="id" value="<%= prof.getIdProfesional() %>">
                                                    <button type="submit" class="btn btn-danger btn-sm" title="Eliminar Especialista">
                                                        <i class="fas fa-trash-alt"></i> Borrar
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    <% } 
                                } else { %>
                                    <tr>
                                        <td colspan="6" class="text-center py-4 text-muted">
                                            <i class="fas fa-user-md fa-2x mb-2 d-block"></i>
                                            No se han registrado profesionales en la base de datos.
                                        </td>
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