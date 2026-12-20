<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../fragments/header.jspf" %>

<a class="back-link" href="${catalogUrl}">← Каталог</a>
<h1>Добавление товара</h1>

<c:if test="${not empty errorMessage}">
    <div class="error" role="alert"><c:out value="${errorMessage}"/></div>
</c:if>

<form method="post" action="${addUrl}" class="panel edit-form">
    <div class="field full">
        <label for="name">Название товара</label>
        <input id="name" name="name" type="text" required maxlength="100"
               placeholder="Например, базовая футболка" value="<c:out value='${param.name}'/>">
    </div>
    <div class="field">
        <label for="category">Категория</label>
        <select id="category" name="category" required>
            <option value="">Выберите категорию</option>
            <c:forEach var="category" items="${categories}">
                <option value="${category}" <c:if test="${category.name() == param.category}">selected</c:if>>
                    <c:out value="${category.title}"/>
                </option>
            </c:forEach>
        </select>
    </div>
    <div class="field">
        <label for="size">Размер</label>
        <input id="size" name="size" type="text" required maxlength="20"
               placeholder="M, L или 44" value="<c:out value='${param.size}'/>">
    </div>
    <div class="field">
        <label for="price">Цена, ₽</label>
        <input id="price" name="price" type="number" min="1" step="1" max="2147483647" required
               value="<c:out value='${param.price}'/>">
    </div>
    <div class="field">
        <label for="quantity">Количество, шт.</label>
        <input id="quantity" name="quantity" type="number" min="0" step="1" max="2147483647" required
               value="<c:out value='${param.quantity}'/>">
    </div>
    <div class="form-actions full">
        <button type="submit" class="button primary">Сохранить товар</button>
        <a class="button secondary" href="${catalogUrl}">Отмена</a>
    </div>
</form>

<%@ include file="../fragments/footer.jspf" %>
