<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<section id="listado-clientes" class="container mt-4 mb-5">

    <div class="card">

        <div class="card-body">

            <!-- Header -->
            <div class="row align-items-center mb-4">

                <div class="col-md-6">

                    <h2 class="panel-title">
                        Listado de Clientes
                    </h2>

                    <p class="panel-subtitle">
                        Consulta y administra los clientes registrados.
                    </p>

                </div>

                <div class="col-md-6">

                    <form action="${pageContext.request.contextPath}/ServletControlador"
                          method="post"
                          class="form-inline justify-content-end">

                        <input type="hidden"
                               name="accion"
                               value="buscar">

                        <input
                                type="text"
                                class="form-control mr-2"
                                name="textoBusqueda"
                                placeholder="Buscar cliente por nombre o NIT..."
                                style="width: 300px;">

                        <button type="submit"
                                class="btn btn-primary mr-2">

                            Buscar

                        </button>

                        <a href="${pageContext.request.contextPath}/ServletControlador"
                           class="btn btn-secondary">

                            Mostrar Todos

                        </a>

                    </form>

                </div>

            </div>

            <!-- tabla -->

            <div class="table-responsive">

                <table class="table table-hover">

                    <thead>

                    <tr>

                        <th>Codigo</th>
                        <th>Nombre / Razon Social</th>
                        <th>NIT</th>
                        <th>Correo</th>
                        <th>Telefono</th>
                        <th>Acciones</th>

                    </tr>

                    </thead>

                    <tbody>

                    <tbody>

                    <c:forEach var="cliente" items="${clientes}">

                        <tr>

                            <td>${cliente.cod_cliente}</td>

                            <td>${cliente.nombre_razon_social}</td>

                            <td>${cliente.identificacion_NIT}</td>

                            <td>${cliente.correo}</td>

                            <td>${cliente.telefono}</td>

                            <td>

                                <a href="${pageContext.request.contextPath}/ServletControlador?accion=editar&cod_cliente=${cliente.cod_cliente}"
                                   class="btn btn-warning btn-sm">

                                    Editar

                                </a>

                                <a href="${pageContext.request.contextPath}/ServletControlador?accion=eliminar&cod_cliente=${cliente.cod_cliente}"
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('¿Esta seguro de eliminar este cliente?');">

                                    Eliminar

                                </a>

                            </td>

                        </tr>

                    </c:forEach>

                    </tbody>


                    </tbody>

                </table>

            </div>

        </div>

    </div>

</section>