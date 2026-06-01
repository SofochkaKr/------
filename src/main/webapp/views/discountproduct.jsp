<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-icons.min.css">
<title>Скидочные акции · Учёт скидочных акций</title>
</head>
<body class="bg-light">

<jsp:include page="/views/header.jsp" />

<main class="container py-4">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h2 class="mb-1"><i class="bi bi-cart-check-fill text-primary me-2"></i>Скидочные акции</h2>
            <p class="text-muted mb-0">Скидки на товары с привязкой к периодам действия</p>
        </div>
        <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#formModal">
            <i class="bi bi-plus-lg me-1"></i> Добавить
        </button>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <div class="card shadow-sm">
        <div class="table-responsive">
            <table class="table table-hover align-middle mb-0">
                <thead class="table-light">
                    <tr>
                            <th style="width: 60px;">ID</th>
                            <th>Товар</th>
                            <th>Тип скидки</th>
                            <th>Статус</th>
                            <th>Дата начала</th>
                            <th>Дата завершения</th>
                            <th class="text-end" style="width: 130px;">Действия</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="item" items="${items}">
                        <tr>
                                <td>${item.id}</td>
                                <td><span class="badge text-bg-light border">${item.productLabel}</span></td>
                                <td><span class="badge text-bg-light border">${item.discountTypeLabel}</span></td>
                                <td><span class="badge text-bg-light border">${item.discountStatusLabel}</span></td>
                                <td>${item.startDate}</td>
                                <td>${item.finishDate}</td>
                            <td class="text-end">
                                <a href="${pageContext.request.contextPath}/discountproduct?action=edit&id=${item.id}"
                                   class="btn btn-sm btn-outline-secondary" title="Редактировать">
                                    <i class="bi bi-pencil-square"></i>
                                </a>
                                <a href="${pageContext.request.contextPath}/discountproduct?action=delete&id=${item.id}"
                                   class="btn btn-sm btn-outline-danger" title="Удалить"
                                   onclick="return confirm('Удалить выбранную запись?');">
                                    <i class="bi bi-x-lg"></i>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty items}">
                        <tr><td colspan="7" class="text-center text-muted py-4">Записи не найдены</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/" class="btn btn-link"><i class="bi bi-arrow-left"></i> На главную</a>
    </div>

    <!-- Модальное окно создания/редактирования -->
    <div class="modal fade" id="formModal" tabindex="-1" aria-hidden="true" <c:if test="${not empty edit}">data-bs-show="true"</c:if>>
        <div class="modal-dialog">
            <div class="modal-content">
                <form method="POST" action="${pageContext.request.contextPath}/discountproduct">
                    <div class="modal-header">
                        <h5 class="modal-title">
                            <c:choose>
                                <c:when test="${not empty edit}"><i class="bi bi-pencil-square me-1"></i>Редактирование</c:when>
                                <c:otherwise><i class="bi bi-plus-circle me-1"></i>Новая запись</c:otherwise>
                            </c:choose>
                        </h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <c:if test="${not empty edit}">
                            <input type="hidden" name="id" value="${edit.id}">
                        </c:if>
                            <div class="mb-3">
                                <label for="productId" class="form-label">Товар</label>
                                <select class="form-select" name="productId" id="productId" required>
                                    <option value="">— выберите —</option>
                                    <c:forEach var="ref" items="${productList}">
                                        <option value="${ref.id}" <c:if test="${not empty edit and edit.productId == ref.id}">selected</c:if>>${ref.nameProduct}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label for="discountTypeId" class="form-label">Тип скидки</label>
                                <select class="form-select" name="discountTypeId" id="discountTypeId" required>
                                    <option value="">— выберите —</option>
                                    <c:forEach var="ref" items="${discountTypeList}">
                                        <option value="${ref.id}" <c:if test="${not empty edit and edit.discountTypeId == ref.id}">selected</c:if>>${ref.discountTypeName}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label for="discountStatusId" class="form-label">Статус</label>
                                <select class="form-select" name="discountStatusId" id="discountStatusId" required>
                                    <option value="">— выберите —</option>
                                    <c:forEach var="ref" items="${discountStatusList}">
                                        <option value="${ref.id}" <c:if test="${not empty edit and edit.discountStatusId == ref.id}">selected</c:if>>${ref.discountStatusName}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="mb-3">
                                <label for="startDate" class="form-label">Дата начала</label>
                                <input type="date" class="form-control" name="startDate" id="startDate" value="${not empty edit ? edit.startDate : ''}">
                            </div>
                            <div class="mb-3">
                                <label for="finishDate" class="form-label">Дата завершения</label>
                                <input type="date" class="form-control" name="finishDate" id="finishDate" value="${not empty edit ? edit.finishDate : ''}">
                            </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Отмена</button>
                        <button type="submit" class="btn btn-primary">Сохранить</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

</main>

<jsp:include page="/views/footer.jsp" />

<script src="${pageContext.request.contextPath}/js/jquery-3.6.4.js"></script>
<script defer src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
<c:if test="${not empty edit}">
<script>
document.addEventListener('DOMContentLoaded', () => {
    new bootstrap.Modal(document.getElementById('formModal')).show();
});
</script>
</c:if>

</body>
</html>
