<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <title>Editar Cliente - Sophy ERP</title>

    <!-- Bootstrap -->
    <link rel="stylesheet"
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">

    <!-- CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">

</head>

<body>

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-body">

            <h2 class="panel-title">
                Actualizar Cliente
            </h2>

            <p class="panel-subtitle">
                Modifique la información del cliente.
            </p>

            <hr>

            <form action="${pageContext.request.contextPath}/ServletControlador"
                  method="post">

                <input type="hidden"
                       name="accion"
                       value="modificar">

                <div class="form-row">

                    <div class="form-group col-md-3">

                        <label>Código</label>

                        <input
                                type="text"
                                class="form-control"
                                name="cod_cliente"
                                value="${cliente.cod_cliente}"
                                readonly>

                    </div>

                    <div class="form-group col-md-9">

                        <label>Nombre / Razón Social</label>

                        <input
                                type="text"
                                class="form-control"
                                name="nombre_razon_social"
                                value="${cliente.nombre_razon_social}"
                                required>

                    </div>

                </div>

                <div class="form-row">

                    <div class="form-group col-md-6">

                        <label>Identificación / NIT</label>

                        <input
                                type="number"
                                class="form-control"
                                name="identificacion_nit"
                                value="${cliente.identificacion_NIT}"
                                required>

                    </div>

                    <div class="form-group col-md-6">

                        <label>Correo</label>

                        <input
                                type="email"
                                class="form-control"
                                name="correo"
                                value="${cliente.correo}"
                                required>

                    </div>

                </div>

                <div class="form-row">

                    <div class="form-group col-md-6">

                        <label>Teléfono</label>

                        <input
                                type="number"
                                class="form-control"
                                name="telefono"
                                value="${cliente.telefono}"
                                required>

                    </div>

                    <div class="form-group col-md-6">

                        <label>Persona de Contacto</label>

                        <input
                                type="text"
                                class="form-control"
                                name="contacto"
                                value="${cliente.contacto}">

                    </div>

                </div>

                <div class="form-group">

                    <label>Dirección</label>

                    <input
                            type="text"
                            class="form-control"
                            name="direccion"
                            value="${cliente.direccion}">

                </div>

                <hr>

                <button type="submit"
                        class="btn btn-primary">

                    Actualizar Cliente

                </button>

                <a href="${pageContext.request.contextPath}/ServletControlador"
                   class="btn btn-secondary">

                    Cancelar

                </a>

            </form>

        </div>

    </div>

</div>

</body>
</html>