<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../fragments/header.jspf" %>

<div class="page-heading">
    <div>
        <h1>Каталог товаров</h1>
        <p class="muted">Найдено: ${items.size()}</p>
    </div>
    <a class="button primary" href="${addUrl}">+ Добавить товар</a>
</div>

<form method="get" action="${catalogUrl}" class="filters">
    <div class="field search-field">
        <label for="q">Поиск по названию</label>
        <input id="q" name="q" type="search" placeholder="Например, футболка"
               value="<c:out value='${query}'/>">
    </div>
    <div class="field">
        <label for="category">Категория</label>
        <select id="category" name="category">
            <option value="">Все категории</option>
            <c:forEach var="category" items="${categories}">
                <option value="${category}" <c:if test="${category == selected}">selected</c:if>>
                    <c:out value="${category.title}"/>
                </option>
            </c:forEach>
        </select>
    </div>
    <label class="checkbox-label">
        <input type="checkbox" name="low" value="true" <c:if test="${lowOnly}">checked</c:if>>
        Только низкие остатки
    </label>
    <div class="filter-actions">
        <button type="submit" class="button primary">Найти</button>
        <a class="button secondary" href="${catalogUrl}">Сбросить</a>
    </div>
</form>

<div class="table-wrap">
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Название</th>
            <th>Категория</th>
            <th>Размер</th>
            <th class="number">Цена, ₽</th>
            <th class="number">Остаток, шт.</th>
            <th>Наличие</th>
            <th>Действие</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${items}">
            <c:url var="detailsUrl" value="/garments/details">
                <c:param name="id" value="${item.id}"/>
            </c:url>
            <tr>
                <td class="muted">${item.id}</td>
                <td class="item-name"><c:out value="${item.name}"/></td>
                <td><c:out value="${item.category.title}"/></td>
                <td><c:out value="${item.size}"/></td>
                <td class="number">${item.price}</td>
                <td class="number">${item.quantity}</td>
                <td><span class="status ${levels[item.id]}"><c:out value="${levels[item.id].title}"/></span></td>
                <td><a class="text-link" href="${detailsUrl}">Открыть</a></td>
            </tr>
        </c:forEach>
        <c:if test="${empty items}">
            <tr><td class="empty" colspan="8">Товары не найдены.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>

<%@ include file="../fragments/footer.jspf" %>
