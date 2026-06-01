<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">
            <i class="bi bi-percent me-2"></i>Учёт скидочных акций
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navMain">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navMain">
            <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/">Главная</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/product">Товары</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/discounttype">Типы скидок</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/discountstatus">Статусы скидок</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/discountproduct">Скидочные акции</a></li>
            </ul>
        </div>
    </div>
</nav>
