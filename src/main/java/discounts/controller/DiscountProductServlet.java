package discounts.controller;

import discounts.entity.DiscountProduct;
import discounts.entity.Product;
import discounts.entity.DiscountType;
import discounts.entity.DiscountStatus;
import discounts.exception.DataAccessException;
import discounts.repository.DiscountProductRepository;
import discounts.repository.ProductRepository;
import discounts.repository.DiscountTypeRepository;
import discounts.repository.DiscountStatusRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * Сервлет-контроллер раздела «Скидочные акции».
 * Поддерживает CRUD-операции по адресу /discountproduct.
 *
 * @author Кричфалуши С.В.
 */
@WebServlet("/discountproduct")
public class DiscountProductServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DiscountProductRepository repository = new DiscountProductRepository();
    private final ProductRepository productRepo = new ProductRepository();
    private final DiscountTypeRepository discountTypeRepo = new DiscountTypeRepository();
    private final DiscountStatusRepository discountStatusRepo = new DiscountStatusRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String idStr  = req.getParameter("id");
        try {
            if ("delete".equals(action) && idStr != null) {
                repository.delete(Long.valueOf(idStr));
                resp.sendRedirect(req.getContextPath() + "/discountproduct");
                return;
            }
            if ("edit".equals(action) && idStr != null) {
                repository.findById(Long.valueOf(idStr))
                          .ifPresent(e -> req.setAttribute("edit", e));
            }
            listAndRender(req, resp);
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("DiscountProductServlet.doGet failed", ex);
            req.setAttribute("error", "Ошибка чтения данных: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            DiscountProduct entity = parseForm(req);
            String idStr = req.getParameter("id");
            if (idStr != null && !idStr.isBlank()) {
                entity.setId(Long.valueOf(idStr));
                repository.update(entity);
            } else {
                repository.save(entity);
            }
            resp.sendRedirect(req.getContextPath() + "/discountproduct");
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("DiscountProductServlet.doPost failed", ex);
            req.setAttribute("error", "Ошибка сохранения: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    private DiscountProduct parseForm(HttpServletRequest req) {
        DiscountProduct e = new DiscountProduct();
        { String v = req.getParameter("productId"); if (v != null && !v.isBlank()) e.setProductId(Long.valueOf(v)); };
        { String v = req.getParameter("discountTypeId"); if (v != null && !v.isBlank()) e.setDiscountTypeId(Long.valueOf(v)); };
        { String v = req.getParameter("discountStatusId"); if (v != null && !v.isBlank()) e.setDiscountStatusId(Long.valueOf(v)); };
        { String v = req.getParameter("startDate"); if (v != null && !v.isBlank()) e.setStartDate(java.time.LocalDate.parse(v)); };
        { String v = req.getParameter("finishDate"); if (v != null && !v.isBlank()) e.setFinishDate(java.time.LocalDate.parse(v)); };
        return e;
    }

    private void listAndRender(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<DiscountProduct> items;
        List<Product> productList;
        List<DiscountType> discountTypeList;
        List<DiscountStatus> discountStatusList;
        try {
            items = repository.findAll();
            productList = productRepo.findAll();
            discountTypeList = discountTypeRepo.findAll();
            discountStatusList = discountStatusRepo.findAll();
        } catch (DataAccessException ex) {
            items = Collections.emptyList();
            productList = Collections.emptyList();
            discountTypeList = Collections.emptyList();
            discountStatusList = Collections.emptyList();
        }
        req.setAttribute("items", items);
        req.setAttribute("productList", productList);
        req.setAttribute("discountTypeList", discountTypeList);
        req.setAttribute("discountStatusList", discountStatusList);
        req.getRequestDispatcher("/views/discountproduct.jsp").forward(req, resp);
    }
}
