package discounts.controller;

import discounts.entity.Product;
import discounts.exception.DataAccessException;
import discounts.repository.ProductRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * Сервлет-контроллер раздела «Товары».
 * Поддерживает CRUD-операции по адресу /product.
 *
 * @author Кричфалуши С.В.
 */
@WebServlet("/product")
public class ProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ProductRepository repository = new ProductRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String idStr  = req.getParameter("id");
        try {
            if ("delete".equals(action) && idStr != null) {
                repository.delete(Long.valueOf(idStr));
                resp.sendRedirect(req.getContextPath() + "/product");
                return;
            }
            if ("edit".equals(action) && idStr != null) {
                repository.findById(Long.valueOf(idStr))
                          .ifPresent(e -> req.setAttribute("edit", e));
            }
            listAndRender(req, resp);
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("ProductServlet.doGet failed", ex);
            req.setAttribute("error", "Ошибка чтения данных: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            Product entity = parseForm(req);
            String idStr = req.getParameter("id");
            if (idStr != null && !idStr.isBlank()) {
                entity.setId(Long.valueOf(idStr));
                repository.update(entity);
            } else {
                repository.save(entity);
            }
            resp.sendRedirect(req.getContextPath() + "/product");
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("ProductServlet.doPost failed", ex);
            req.setAttribute("error", "Ошибка сохранения: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    private Product parseForm(HttpServletRequest req) {
        Product e = new Product();
        { String v = req.getParameter("nameProduct"); e.setNameProduct(v != null ? v.trim() : null); };
        { String v = req.getParameter("trademark"); e.setTrademark(v != null ? v.trim() : null); };
        { String v = req.getParameter("count"); if (v != null && !v.isBlank()) e.setCount(Integer.valueOf(v)); };
        { String v = req.getParameter("cost"); if (v != null && !v.isBlank()) e.setCost(new java.math.BigDecimal(v.replace(',', '.'))); };
        return e;
    }

    private void listAndRender(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Product> items;
        try {
            items = repository.findAll();
        } catch (DataAccessException ex) {
            items = Collections.emptyList();
        }
        req.setAttribute("items", items);
        req.getRequestDispatcher("/views/product.jsp").forward(req, resp);
    }
}
