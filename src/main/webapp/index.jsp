<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="css/bootstrap.min.css">
<link rel="stylesheet" href="css/bootstrap-icons.min.css">
<title>Учёт скидочных акций</title>
</head>
<body class="bg-light">

<jsp:include page="/views/header.jsp" />

<main class="container py-5">
    <div class="text-center mb-5">
        <h1 class="display-5 fw-bold">Учёт скидочных акций</h1>
        <p class="lead text-muted">Информационная подсистема магазина</p>
    </div>

    <div class="row">
            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body d-flex flex-column">
                        <div class="text-primary mb-3" style="font-size: 2.5rem;">
                            <i class="bi bi-box-seam-fill"></i>
                        </div>
                        <h5 class="card-title">Товары</h5>
                        <p class="card-text text-muted flex-grow-1">Каталог товаров ассортимента магазина</p>
                        <a href="product" class="btn btn-outline-primary mt-2">
                            Перейти <i class="bi bi-arrow-right"></i>
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body d-flex flex-column">
                        <div class="text-primary mb-3" style="font-size: 2.5rem;">
                            <i class="bi bi-percent"></i>
                        </div>
                        <h5 class="card-title">Типы скидок</h5>
                        <p class="card-text text-muted flex-grow-1">Виды скидочных акций и их параметры</p>
                        <a href="discounttype" class="btn btn-outline-primary mt-2">
                            Перейти <i class="bi bi-arrow-right"></i>
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body d-flex flex-column">
                        <div class="text-primary mb-3" style="font-size: 2.5rem;">
                            <i class="bi bi-bookmark-check-fill"></i>
                        </div>
                        <h5 class="card-title">Статусы скидок</h5>
                        <p class="card-text text-muted flex-grow-1">Возможные статусы скидочных акций</p>
                        <a href="discountstatus" class="btn btn-outline-primary mt-2">
                            Перейти <i class="bi bi-arrow-right"></i>
                        </a>
                    </div>
                </div>
            </div>

            <div class="col-md-6 col-lg-3 mb-4">
                <div class="card h-100 shadow-sm">
                    <div class="card-body d-flex flex-column">
                        <div class="text-primary mb-3" style="font-size: 2.5rem;">
                            <i class="bi bi-cart-check-fill"></i>
                        </div>
                        <h5 class="card-title">Скидочные акции</h5>
                        <p class="card-text text-muted flex-grow-1">Скидки на товары с привязкой к периодам действия</p>
                        <a href="discountproduct" class="btn btn-outline-primary mt-2">
                            Перейти <i class="bi bi-arrow-right"></i>
                        </a>
                    </div>
                </div>
            </div>
    </div>
</main>

<jsp:include page="/views/footer.jsp" />

<script src="js/jquery-3.6.4.js"></script>
<script defer src="js/bootstrap.bundle.min.js"></script>
</body>
</html>
