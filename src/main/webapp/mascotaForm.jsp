<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

  <meta charset="UTF-8">

  <title>Nueva Mascota</title>

  <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/estilos.css">

</head>
<body>

<div class="contenedor-form">

  <div class="card">

    <h2>Nueva Mascota</h2>

    <form method="post"
          action="${pageContext.request.contextPath}/inicio">

      <label>Nombre:</label>

      <input type="text"
             name="nombre"
             required>

      <label>Edad:</label>

      <input type="number"
             name="edad"
             min="0"
             required>

      <label>Peso (kg):</label>

      <input type="number"
             name="peso"
             step="0.01"
             min="0"
             required>

      <label>Especie:</label>

      <select name="especieId" required>

        <option value="">Seleccione una especie</option>

        <c:forEach var="e" items="${listaEspecies}">

          <option value="${e.idEspecie}">
              ${e.nombre}
          </option>

        </c:forEach>

      </select>

      <label>Veterinario:</label>

      <select name="veterinarioId" required>

        <option value="">Seleccione un veterinario</option>

        <c:forEach var="v" items="${listaVeterinarios}">

          <option value="${v.idVeterinario}">
              ${v.nombre}
          </option>

        </c:forEach>

      </select>

      <label>Dueño:</label>

      <select name="duenoId" required>

        <option value="">Seleccione un dueño</option>

        <c:forEach var="d" items="${listaDuenos}">

          <option value="${d.idDueno}">
              ${d.nombre}
          </option>

        </c:forEach>

      </select>

      <div class="botones-form">

        <button type="submit">
          Guardar
        </button>

        <a class="btn btn-regresar"
           href="${pageContext.request.contextPath}/inicio">
          Cancelar
        </a>

      </div>

    </form>

  </div>

</div>

</body>
</html>