<%@page import="Controller.Pacientes"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>

<%
    List<Pacientes> listaPacientes = (List<Pacientes>) request.getAttribute("listaPacientes");
    String resultado = (String) session.getAttribute("resultado");
    if (resultado != null) {
        session.removeAttribute("resultado");
    }
%>

<div class="container-fluid">
    
    <div class="row mb-4">
        <div class="col-12">
            <h2 class="titulo font-weight-bold text-dark m-0" style="font-size: 1.6rem;">
                <i class="fas fa-user-injured text-primary me-2"></i> Control de Pacientes
            </h2>
            <p class="text-muted small m-0 mt-1">Gestione el ingreso, actualización de datos y expedientes de pacientes de la clínica.</p>
        </div>
    </div>

    <% if (resultado != null) { %>
        <div class="alert alert-info alert-dismissible fade show border-0 shadow-sm mb-4" role="alert">
            <i class="fas fa-info-circle me-2"></i> <%= resultado %>
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    <% } %>

    <div class="row g-4">
        
        <div class="col-xl-4 col-lg-5">
            <div class="card shadow-sm border-0 bg-white">
                <div class="card-header bg-primary text-white py-3 border-0">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-user-plus me-2"></i> Registrar Paciente</h5>
                </div>
                <div class="card-body p-4">
                    <form action="svPacientes" method="POST">
                        <input type="hidden" name="accion" value="agregar">

                        <div class="mb-3">
                            <label class="form-label fw-bold text-secondary small">Cédula / Identificación</label>
                            <input type="text" name="cedula" class="form-control bg-light" placeholder="Ej: 11223344" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold text-secondary small">Nombres</label>
                            <input type="text" name="nombres" class="form-control bg-light" placeholder="Nombres del paciente" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold text-secondary small">Apellidos</label>
                            <input type="text" name="apellidos" class="form-control bg-light" placeholder="Apellidos del paciente" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold text-secondary small">Teléfono de Contacto</label>
                            <input type="text" name="telefono" class="form-control bg-light" placeholder="Ej: 3001234567" required>
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-bold text-secondary small">Dirección de Residencia</label>
                            <input type="text" name="direccion" class="form-control bg-light" placeholder="Ej: Calle 45 #12-34" required>
                        </div>

                        <div class="d-grid">
                            <button type="submit" class="btn btn-dark fw-bold py-2">
                                <i class="fas fa-save me-1"></i> Guardar Paciente
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <div class="col-xl-8 col-lg-7">
            <div class="card shadow-sm border-0 bg-white">
                <div class="card-header bg-dark text-white py-3 border-0">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-users me-2"></i> Base de Pacientes Activos</h5>
                </div>
                <div class="card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle mb-0">
                            <thead class="table-light text-secondary text-uppercase fs-7">
                                <tr>
                                    <th class="ps-4 py-3">Identificación</th>
                                    <th class="py-3">Paciente</th>
                                    <th class="py-3">Contacto</th>
                                    <th class="text-center py-3 pe-4" style="width: 180px;">Acciones</th>
                                </tr>
                            </thead>
                            <tbody class="fs-6">
                                <% if (listaPacientes != null && !listaPacientes.isEmpty()) {
                                    for (Pacientes pac : listaPacientes) { %>
                                        <tr>
                                            <td class="ps-4 fw-bold text-secondary">CC <%= pac.getCedula() %></td>
                                            <td class="fw-bold text-dark">
                                                <%= pac.getNombres() %> <%= pac.getApellidos() %>
                                            </td>
                                            <td>
                                                <div class="small"><i class="fas fa-phone text-muted me-1"></i> <%= pac.getTelefono() %></div>
                                                <div class="small text-muted"><i class="fas fa-map-marker-alt me-1"></i> <%= pac.getDireccion() %></div>
                                            </td>
                                            <td class="text-center pe-4">
                                                <div class="d-flex justify-content-center align-items-center">
                                                    
                                                    <a href="svPacientes?accion=cargar&id=<%= pac.getIdpaciente() %>" class="btn btn-outline-warning btn-sm px-2 me-2">
                                                        <i class="fas fa-edit me-1"></i>Editar
                                                    </a>

                                                    <form action="svPacientes" method="POST" class="m-0" onsubmit="return confirm('¿Eliminar de forma permanente a este paciente?')">
                                                        <input type="hidden" name="accion" value="eliminar">
                                                        <input type="hidden" name="id" value="<%= pac.getIdpaciente() %>">
                                                        <button type="submit" class="btn btn-outline-danger btn-sm px-2">
                                                            <i class="fas fa-trash-alt"></i>
                                                        </button>
                                                    </form>
                                                    
                                                </div>
                                            </td>
                                        </tr>
                                <%  } 
                                } else { %>
                                    <tr>
                                        <td colspan="4" class="text-center py-5 text-muted">
                                            <i class="fas fa-user-injured fa-3x text-secondary mb-3"></i>
                                            <h5 class="fw-bold text-secondary">No hay pacientes registrados</h5>
                                            <p class="small text-muted mb-0">Use el formulario de la izquierda para ingresar el primero.</p>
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