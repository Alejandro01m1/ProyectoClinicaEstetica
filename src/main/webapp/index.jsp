<%@page contentType="text/html" pageEncoding="UTF-8"%>

<jsp:include page="header.jsp"/>
<jsp:include page="navbar.jsp"/>

<div class="container my-5">
    <div class="row mb-5">
        <div class="col-12 text-center">
            <h1 class="titulo display-5 fw-bold mb-2">Panel de Control Estético</h1>
            <p class="text-muted text-uppercase tracking-wider">Sistema Integral de Gestión de Pacientes y Tratamientos</p>
            <hr class="mx-auto" style="width: 80px; border-top: 3px solid var(--bs-primary); opacity: 1;">
        </div>
    </div>

    <div class="row g-4 justify-content-center">
        
        <div class="col-lg-4 col-md-6">
            <div class="card shadow-sm h-100 text-center border-0 py-3">
                <div class="card-body d-flex flex-column justify-content-between">
                    <div>
                        <div class="mb-3 text-primary">
                            <i class="fas fa-user-injured fa-3x"></i>
                        </div>
                        <h4 class="card-title fw-bold text-dark">Pacientes</h4>
                        <p class="card-text text-muted small px-2">Registro, control, datos personales y de contacto de todos tus clientes.</p>
                    </div>
                    <div class="d-grid gap-2 px-3 mt-4">
                        <a href="svPacientes" class="btn btn-outline-primary btn-sm fw-bold">Administrar Pacientes</a>
                    </div>
                </div>
            </div>
        </div>

        <div class="col-lg-4 col-md-6">
            <div class="card shadow-sm h-100 text-center border-0 py-3">
                <div class="card-body d-flex flex-column justify-content-between">
                    <div>
                        <div class="mb-3 text-success">
                            <i class="fas fa-user-md fa-3x"></i>
                        </div>
                        <h4 class="card-title fw-bold text-dark">Profesionales</h4>
                        <p class="card-text text-muted small px-2">Control del staff de médicos especialistas, esteticistas, cosmiatras y cargos.</p>
                    </div>
                    <div class="d-grid gap-2 px-3 mt-4">
                        <a href="svProfesionales" class="btn btn-outline-success btn-sm fw-bold">Administrar Staff</a>
                    </div>
                </div>
            </div>
        </div>

        <div class="col-lg-4 col-md-6">
            <div class="card shadow-sm h-100 text-center border-0 py-3">
                <div class="card-body d-flex flex-column justify-content-between">
                    <div>
                        <div class="mb-3 text-info">
                            <i class="fas fa-notes-medical fa-3x"></i>
                        </div>
                        <h4 class="card-title fw-bold text-dark">Perfiles Estéticos</h4>
                        <p class="card-text text-muted small px-2">Valoraciones clínicas iniciales, diagnósticos de tipos de piel y motivos de consulta.</p>
                    </div>
                    <div class="d-grid gap-2 px-3 mt-4">
                        <a href="svPerfilEstetico" class="btn btn-outline-info btn-sm fw-bold">Ver Expedientes</a>
                    </div>
                </div>
            </div>
        </div>

        <div class="col-lg-4 col-md-6">
            <div class="card shadow-sm h-100 text-center border-0 py-3">
                <div class="card-body d-flex flex-column justify-content-between">
                    <div>
                        <div class="mb-3 text-warning">
                            <i class="fas fa-spa fa-3x"></i>
                        </div>
                        <h4 class="card-title fw-bold text-dark">Tratamientos</h4>
                        <p class="card-text text-muted small px-2">Configuración y costos de procedimientos (Botox, Peeling, Limpiezas) y citas.</p>
                    </div>
                    <div class="d-grid gap-2 px-3 mt-4">
                        <a href="svTratamientos" class="btn btn-outline-warning btn-sm fw-bold text-dark">Gestionar Catálogo</a>
                    </div>
                </div>
            </div>
        </div>



    </div>
</div>

<jsp:include page="footer.jsp"/>