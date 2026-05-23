<%@page contentType="text/html" pageEncoding="UTF-8"%>

<link rel="stylesheet" href="css/navbar.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

<!-- SIDEBAR -->
<div class="sidebar">

    <div class="logo">
        <i class="fas fa-hand-holding-medical"></i>
        <span>Estética Clinical</span>
    </div>

    <ul class="menu">

        <li>
            <a href="index.jsp">
                <i class="fas fa-home"></i>
                Inicio 
            </a>
        </li>

        <li>
            <a href="svPacientes">
                <i class="fas fa-user-injured"></i>
                Pacientes
            </a>
        </li>

        <li>
            <a href="svPerfilEstetico">
                <i class="fas fa-notes-medical"></i>
                Perfiles Estéticos
            </a>
        </li>

        <li>
            <a href="buscarPerfil.jsp">
                <i class="fas fa-search"></i>
                Buscar por ID
            </a>
        </li>

        <li>
            <a href="svProfesionales">
                <i class="fas fa-user-md"></i>
                Personal 
            </a>
        </li>
        <li class="nav-item">
            <a class="nav-link text-white fw-bold" href="svTratamientos">
                <i class="fas fa-spa text-warning me-2"></i>Tratamientos
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link text-white fw-bold" href="svHistorial">
                <i class="fas fa-file-medical text-warning me-2"></i>Historial Clínico
            </a>
        </li>


        <li>
            <a href="svCerrarSesion">
                <i class="fas fa-sign-out-alt"></i>
                Cerrar Sesión
            </a>
        </li>

    </ul>

</div>

<!-- CONTENIDO PRINCIPAL -->
<div class="main-content">

    <!-- TOPBAR -->
    <nav class="topbar">

        <div class="topbar-left">
            <span class="panel-title">
                Panel de Administración Estética
            </span>
        </div>

        <div class="topbar-right">

            <div class="admin-box">

                <i class="fas fa-user-circle"></i>

                <div>
                    <strong>Administrador</strong>
                    <p>Clínica de Especialistas</p>
                </div>

            </div>

        </div>

    </nav>

    <div class="content">