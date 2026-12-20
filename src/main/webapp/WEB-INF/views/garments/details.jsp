<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="../fragments/header.jspf" %>
<c:url var="stockUrl" value="/garments/stock"/>
<c:url var="deleteUrl" value="/garments/delete"/>

<a class="back-link" href="${catalogUrl}">← Каталог</a>
<div class="page-heading">
    <div>
        <h1><c:out value="${item.name}"/></h1>
        <p class="muted">Товар № ${item.id}</p>
    </div>
    <span class="status ${level}"><c:out value="${level.title}"/></span>
</div>

<dl class="panel product-info">
    <div><dt>Категория</dt><dd><c:out value="${item.category.title}"/></dd></div>
    <div><dt>Размер</dt><dd><c:out value="${item.size}"/></dd></div>
    <div><dt>Цена</dt><dd>${item.price} ₽</dd></div>
    <div><dt>На складе</dt><dd>${item.quantity} шт.</dd></div>
</dl>

<div class="stock-actions">
    <form method="post" action="${stockUrl}" class="panel">
        <h2>Продажа</h2>
        <input type="hidden" name="id" value="${item.id}">
        <input type="hidden" name="action" value="sell">
        <div class="field">
            <label for="sell-amount">Количество для продажи</label>
            <input id="sell-amount" type="number" name="amount" min="1" max="${item.quantity}"
                   step="1" required <c:if test="${item.quantity == 0}">disabled</c:if>>
        </div>
        <button type="submit" class="button primary" <c:if test="${item.quantity == 0}">disabled</c:if>>Продать</button>
        <c:if test="${item.quantity == 0}"><p class="muted">Товар закончился.</p></c:if>
    </form>
    <form method="post" action="${stockUrl}" class="panel">
        <h2>Пополнение склада</h2>
        <input type="hidden" name="id" value="${item.id}">
        <input type="hidden" name="action" value="restock">
        <div class="field">
            <label for="restock-amount">Количество для пополнения</label>
            <input id="restock-amount" type="number" name="amount" min="1" max="2147483647" step="1" required>
        </div>
        <button type="submit" class="button primary">Пополнить</button>
    </form>
</div>

<form class="delete-form" method="post" action="${deleteUrl}"
      onsubmit="return confirm('Удалить этот товар из каталога?');">
    <input type="hidden" name="id" value="${item.id}">
    <button class="button danger" type="submit">Удалить товар</button>
</form>

<%@ include file="../fragments/footer.jspf" %>
