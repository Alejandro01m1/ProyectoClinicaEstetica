<%@page import="Controller.PerfilEstetico"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>

<div class="container my-4">
    
    <h2 class="titulo mb-4">Consultar Expediente Estético</h2>

    <div class="row g-4">
        
        <div class="col-md-5">
            <div class="card shadow-sm border-0 mb-4">
                <div class="card-header bg-primary text-white py-3">
                    <h5 class="card-title mb-0 fw-bold"><i class="fas fa-search"></i> Sistema de Búsqueda</h5>
                </div>
                <div class="card-body">
                    <form action="svPerfilEstetico" method="GET">
                        <div class="mb-3">
                            <label class="form-label fw-bold">Ingrese el ID del Perfil Clínico:</label>
                            <div class="input-group">
                                <span class="input-group-text"><i class="fas fa-key text-muted"></i></span>
                                <input type="number" name="id" class="form-control" placeholder="Ej: 1" min="1" required>
                            </div>
                        </div>

                        <div class="d-flex gap-2">
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-search"></i> Consultar
                            </button>
                            <a href="gestionarPerfiles.jsp" class="btn btn-light border">
                                <i class="fas fa-arrow-left"></i> Volver
                            </a>
                        </div>
                    </form>
                </div>
            </div>
            
            <%
                PerfilEstetico pe = (PerfilEstetico) request.getAttribute("perfilEstetico");
                String error = (String) request.getAttribute("error");
            %>

            <% if (error != null) { %>
                <div class="alert alert-danger alert-dismissible fade show shadow-sm" role="alert">
                    <i class="fas fa-exclamation-triangle me-2"></i> <%= error %>
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            <% } %>
        </div>

        <div class="col-md-7">
            <% if (pe != null) { %>
                <div class="card shadow-sm border-0">
                    <div class="card-header bg-dark text-white py-3 d-flex justify-content-between align-middle">
                        <h5 class="card-title mb-0 fw-bold"><i class="fas fa-id-card"></i> Ficha Clínica No. <%= pe.getIdPerfil() %></h5>
                        <span class="badge bg-success py-2 px-3">Activo</span>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-sm-7 fs-6">
                                <p class="mb-2">
                                    <strong class="text-primary"><i class="fas fa-user-circle me-1"></i> Paciente:</strong><br>
                                    <span class="ps-3 text-dark fw-bold"><%= pe.getPaciente().getNombres() %> <%= pe.getPaciente().getApellidos() %></span>
                                </p>
                                <p class="mb-2">
                                    <strong class="text-primary"><i class="fas fa-bullseye me-1"></i> Motivo:</strong><br>
                                    <span class="ps-3"><%= pe.getMotivoConsulta() %></span>
                                </p>
                                <p class="mb-2">
                                    <strong class="text-primary"><i class="fas fa-map-marker-alt me-1"></i> Zona:</strong><br>
                                    <span class="ps-3"><%= pe.getDetallesZona() %></span>
                                </p>
                                <p class="mb-2">
                                    <strong class="text-primary"><i class="fas fa-fingerprint me-1"></i> Tipo de Piel:</strong><br>
                                    <span class="ps-3 badge bg-secondary mt-1"><%= pe.getTipoPiel().getNombre() %></span>
                                </p>
                                <p class="mb-0">
                                    <strong class="text-primary"><i class="fas fa-info-circle me-1"></i> Perfil:</strong><br>
                                    <span class="ps-3"><%= pe.getEdad() %> años (<%= pe.getGenero() %>)</span>
                                </p>
                            </div>
                            
                            <div class="col-sm-5 text-center mt-3 mt-sm-0">
                                <label class="form-label fw-bold text-muted small mb-2"><i class="fas fa-camera"></i> Registro Fotográfico</label>
                                <img src="<%= pe.getFoto() %>" 
                                     class="img-fluid rounded shadow border"
                                     style="width:200px; height:200px; object-fit:cover;"
                                     onerror="this.src='https://placehold.co/200x200?text=Sin+Foto'">
                            </div>
                        </div>
                    </div>
                </div>
            <% } else { %>
                <div class="card shadow-sm border-0 h-100 d-flex justify-content-center align-items-center p-5 text-muted bg-light text-center" style="min-height: 250px;">
                    <div>
                        <i class="fas fa-folder-open fa-3x mb-3 text-secondary"></i>
                        <h5>Esperando Consulta</h5>
                        <p class="small mb-0">Ingrese un ID en el buscador de la izquierda para extraer el expediente médico.</p>
                    </div>
                </div>
            <% } %>
        </div>

    </div>
</div>

<jsp:include page="footer.jsp"/>