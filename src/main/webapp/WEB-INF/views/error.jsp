<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="fragments/header.jspf" %>

<c:set var="status" value="${empty errorStatus ? requestScope['jakarta.servlet.error.status_code'] : errorStatus}"/>
<section class="panel error-page">
    <h1>Ошибка <c:out value="${status}"/></h1>
    <c:choose>
        <c:when test="${not empty errorMessage}">
            <p><c:out value="${errorMessage}"/></p>
        </c:when>
        <c:when test="${status == 404}">
            <p>Запрошенная страница или товар не найдены.</p>
        </c:when>
        <c:otherwise>
            <p>Не удалось выполнить запрос. Проверьте подключение к базе данных и попробуйте снова.</p>
        </c:otherwise>
    </c:choose>
    <a class="button primary" href="${catalogUrl}">Вернуться в каталог</a>
</section>
<%@ include file="fragments/footer.jspf" %>
