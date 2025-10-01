<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Detalle de la Canción</title>
</head>
<body>
    <h1>Detalle de la Canción</h1>

    <p><strong>Título:</strong> <c:out value="${cancion.titulo}" /></p>
    <p><strong>Artista:</strong> <c:out value="${cancion.artista}" /></p>
    <p><strong>Álbum:</strong> <c:out value="${cancion.album}" /></p>
    <p><strong>Género:</strong> <c:out value="${cancion.genero}" /></p>
    <p><strong>Idioma:</strong> <c:out value="${cancion.idioma}" /></p>

    <br>
    <form action="${pageContext.request.contextPath}/canciones/eliminar/${cancion.id}" method="get" style="display:inline;">
    <button type="submit" onclick="return confirm('¿Seguro que deseas eliminar esta canción?');">Eliminar Canción</button>
    </form>
    <form action="${pageContext.request.contextPath}/canciones/formulario/editar/${cancion.id}" method="get" style="display:inline;">
    <button type="submit">Editar Canción</button>
    </form>
    <a href="/canciones">Volver a lista de canciones</a>
</body>
</html>