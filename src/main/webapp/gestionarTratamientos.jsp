<%@page import="Controller.Tratamientos"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>
<%
    List<Tratamientos> listaTratamientos = (List<Tratamientos>) request.getAttribute("listaTratamientos");
    List<String[]> listaProfFake = (List<String[]>) request.getAttribute("listaProfesionalesFake");
    String resultado = (String) session.getAttribute("resultado");
    if (resultado != null) session.removeAttribute("resultado");
%>
<div class="container-fluid mt-4">
    <div class="row mb-4">
        <div class="col-12">
            <h2 class="titulo font-weight-bold text-dark"><i class="fas fa-spa text-primary me-2"></i> Catálogo de Tratamientos</h2>
        </div>
    </div>
    
    <% if (resultado != null) { %>
        <div class="alert alert-info"><%= resultado %></div>
    <% } %>

    <div class="row g-4">
        <div class="col-md-4">
            <div class="card shadow-sm border-0">
                <div class="card-header bg-primary text-white"><h5>Nuevo Servicio</h5></div>
                <div class="card-body">
                    <form action="svTratamientos" method="POST">
                        <input type="hidden" name="accion" value="agregar">
                        <div class="mb-3"><label class="form-label small fw-bold">Nombre</label><input type="text" name="nombreTx" class="form-control" required></div>
                        <div class="mb-3"><label class="form-label small fw-bold">Precio</label><input type="number" step="0.01" name="precio" class="form-control" required></div>
                        <div class="mb-3"><label class="form-label small fw-bold">Profesional</label>
                            <select name="idProfesional" class="form-select" required>
                                <% if (listaProfFake != null) { for(String[] f : listaProfFake) { %>
                                    <option value="<%= f[0] %>"><%= f[1] %></option>
                                <% }} %>
                            </select>
                        </div>
                        <div class="mb-3"><label class="form-label small fw-bold">Descripción</label><textarea name="descripcionTx" class="form-control" rows="2"></textarea></div>
                        <button type="submit" class="btn btn-dark w-100">Registrar</button>
                    </form>
                </div>
            </div>
        </div>
        <div class="col-md-8">
            <div class="card shadow-sm border-0">
                <div class="card-header bg-dark text-white"><h5>Servicios Activos</h5></div>
                <div class="card-body p-0">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-light">
                            <tr><th>Nombre</th><th>Precio</th><th>Especialista</th><th class="text-center">Acciones</th></tr>
                        </thead>
                        <tbody>
                            <% if (listaTratamientos != null) { for (Tratamientos t : listaTratamientos) { %>
                                <tr>
                                    <td><%= t.getNombreTx() %></td>
                                    <td>$<%= t.getPrecio() %></td>
                                    <td><%= (t.getNombreProfesional() != null) ? t.getNombreProfesional() : "Asignado" %></td>
                                    <td class="text-center">
                                        <a href="svTratamientos?accion=cargar&id=<%= t.getIdTx() %>" class="btn btn-outline-warning btn-sm">Editar</a>
                                        <form action="svTratamientos" method="POST" class="d-inline" onsubmit="return confirm('¿Eliminar?')">
                                            <input type="hidden" name="accion" value="eliminar"><input type="hidden" name="id" value="<%= t.getIdTx() %>">
                                            <button type="submit" class="btn btn-outline-danger btn-sm">Borrar</button>
                                        </form>
                                    </td>
                                </tr>
                            <% }} %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>
<jsp:include page="footer.jsp"/>
