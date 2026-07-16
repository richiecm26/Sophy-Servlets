<section id="cliente-panel" class="container mt-4">

    <div class="card">

        <div class="card-body">

            <div class="row">

                <div class="col-lg-9">

                    <h2 class="panel-title">
                        Gestion de Clientes
                    </h2>

                    <p class="panel-subtitle">
                        Administra la informacion de tus clientes.
                    </p>

                    <hr>

                    <h4 class="mt-4">
                        Datos del Cliente
                    </h4>

                    <form id="formCliente"
                          class="mt-4"
                          action="${pageContext.request.contextPath}/ServletControlador"
                          method="post">

                        <input type="hidden" name="accion" value="insertar">

                        <!-- Aquí empiezan los demás campos -->

                        <div class="form-row">

                            <div class="form-group col-md-6">

                                <label for="nombre_razon_social">
                                    Nombre / Razon Social
                                </label>

                                <input
                                        type="text"
                                        class="form-control"
                                        id="nombre_razon_social"
                                        name="nombre_razon_social"
                                        placeholder="Ingrese el nombre o razon social">

                            </div>

                            <div class="form-group col-md-6">

                                <label for="Identificacion_NIT">
                                    Identificacion / NIT
                                </label>

                                <input
                                        type="number"
                                        class="form-control"
                                        id="identificacion_nit"
                                        name="identificacion_nit"
                                        placeholder="Ingrese el NIT">

                            </div>

                        </div>

                        <div class="form-row">

                            <div class="form-group col-md-6">

                                <label for="correo">
                                    Correo Electronico
                                </label>

                                <input
                                        type="email"
                                        class="form-control"
                                        id="correo"
                                        name="correo"
                                        placeholder="ejemplo@correo.com">

                            </div>

                            <div class="form-group col-md-6">

                                <label for="Telefono">
                                    Telefono
                                </label>

                                <input
                                        type="number"
                                        class="form-control"
                                        id="telefono"
                                        name="telefono"
                                        placeholder="Ingrese el telefono">

                            </div>

                        </div>

                        <div class="form-row">

                            <div class="form-group col-md-6">

                                <label for="contacto">
                                    Persona de Contacto
                                </label>

                                <input
                                        type="text"
                                        class="form-control"
                                        id="contacto"
                                        name="contacto"
                                        placeholder="Ingrese el contacto">

                            </div>

                            <div class="form-group col-md-6">

                                <label for="direccion">
                                    Direccion
                                </label>

                                <input
                                        type="text"
                                        class="form-control"
                                        id="direccion"
                                        name="direccion"
                                        placeholder="Ingrese la direccion">

                            </div>

                        </div>

                    </form>

                </div>

                <div class="col-lg-3">

                    <div class="acciones-panel">

                        <h4>
                            Acciones
                        </h4>

                        <button
                                type="submit"
                                form="formCliente"
                                class="btn btn-primary btn-block mb-3">

                            Crear Cliente

                        </button>


                        <button type="reset"
                                form="formCliente"
                                class="btn btn-outline-primary btn-block">

                            Limpiar

                        </button>
                    </div>

                </div>

            </div>

        </div>

    </div>

</section>