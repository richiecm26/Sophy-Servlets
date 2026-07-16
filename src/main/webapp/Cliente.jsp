<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1">

    <title>Sophy ERP | Gestión de Clientes</title>

    <!-- Bootstrap CSS -->
    <link rel="stylesheet"
          href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">

    <!-- Font Awesome -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

    <!-- Google Font -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
          rel="stylesheet">

    <!-- Sophy CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">

</head>

<body>

<!-- Cabecero -->
<jsp:include page="/WEB-INF/paginas/comunes/cabecero.jsp"/>

<!-- Panel de Gestión -->
<jsp:include page="/WEB-INF/paginas/comunes/botonesNavegacion.jsp"/>

<!-- Tabla -->
<jsp:include page="/WEB-INF/paginas/Cliente/listadoCliente.jsp"/>

<!-- Pie de Página -->
<jsp:include page="/WEB-INF/paginas/comunes/piePagina.jsp"/>

</body>

</html>