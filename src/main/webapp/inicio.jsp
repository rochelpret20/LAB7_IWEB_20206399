<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Veterinaria - Mascotas</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/estilos.css">

</head>
<body>

<div class="contenedor">

    <h1>Lista de Mascotas</h1>

    <div class="barra-superior">

        <a class="btn btn-nuevo"
           href="${pageContext.request.contextPath}/inicio?action=nuevo">
            Nueva Mascota
        </a>

    </div>

    <div class="filtro-especie">

        <label>Filtrar por especie:</label>

        <form method="get"
              action="${pageContext.request.contextPath}/inicio">

            <select name="especieId"
                    onchange="this.form.submit()">

                <option value="0">Todas las especies</option>

                <c:forEach var="e" items="${listaEspecies}">

                    <option value="${e.idEspecie}"
                        ${especieSeleccionada == e.idEspecie ? 'selected' : ''}>
                            ${e.nombre}
                    </option>

                </c:forEach>

            </select>

        </form>

    </div>

    <table>

        <thead>

        <tr>
            <th>ID</th>
            <th>Nombre</th>
            <th>Edad</th>
            <th>Peso</th>
            <th>Especie</th>
            <th>Veterinario</th>
            <th>Dueño</th>
            <th>Acción</th>
        </tr>

        </thead>

        <tbody>

        <c:forEach var="m" items="${listaMascotas}">

            <tr>

                <td>${m.idMascota}</td>

                <td>${m.nombre}</td>

                <td>${m.edad}</td>

                <td>${m.peso}</td>

                <td>${m.nombreEspecie}</td>

                <td>${m.nombreVeterinario}</td>

                <td>${m.nombreDueno}</td>

                <td>

                    <a class="btn btn-borrar"
                       href="${pageContext.request.contextPath}/inicio?action=borrar&id=${m.idMascota}"
                       onclick="return confirm('¿Está seguro de eliminar esta mascota?');">
                        Borrar
                    </a>

                </td>

            </tr>

        </c:forEach>

        </tbody>

    </table>

</div>

</body>
</html>