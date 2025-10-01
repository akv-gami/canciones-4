<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Canción</title>
</head>
<body>
    <h1>Editar Canción</h1>
    <form:form method="post" modelAttribute="cancion" action="${pageContext.request.contextPath}/canciones/procesa/editar/${cancion.id}">
        <table>
            <tr>
                <td><form:label path="titulo">Título:</form:label></td>
                <td>
                    <form:input path="titulo" />
                    <form:errors path="titulo" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td><form:label path="artista">Artista:</form:label></td>
                <td>
                    <form:input path="artista" />
                    <form:errors path="artista" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td><form:label path="album">Álbum:</form:label></td>
                <td>
                    <form:input path="album" />
                    <form:errors path="album" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td><form:label path="genero">Género:</form:label></td>
                <td>
                    <form:input path="genero" />
                    <form:errors path="genero" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td><form:label path="idioma">Idioma:</form:label></td>
                <td>
                    <form:input path="idioma" />
                    <form:errors path="idioma" cssClass="error"/>
                </td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="Actualizar Canción" />
                </td>
            </tr>
        </table>
    </form:form>
    <br>
    <a href="${pageContext.request.contextPath}/canciones">Volver a lista de canciones</a>
</body>
</html>