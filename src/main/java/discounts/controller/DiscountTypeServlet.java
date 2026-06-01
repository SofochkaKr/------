package discounts.controller;

import discounts.entity.DiscountType;
import discounts.exception.DataAccessException;
import discounts.repository.DiscountTypeRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * Сервлет-контроллер раздела «Типы скидок».
 * Поддерживает CRUD-операции по адресу /discounttype.
 *
 * @author Кричфалуши С.В.
 */
@WebServlet("/discounttype")
public class DiscountTypeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DiscountTypeRepository repository = new DiscountTypeRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String idStr  = req.getParameter("id");
        try {
            if ("delete".equals(action) && idStr != null) {
                repository.delete(Long.valueOf(idStr));
                resp.sendRedirect(req.getContextPath() + "/discounttype");
                return;
            }
            if ("edit".equals(action) && idStr != null) {
                repository.findById(Long.valueOf(idStr))
                          .ifPresent(e -> req.setAttribute("edit", e));
            }
            listAndRender(req, resp);
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("DiscountTypeServlet.doGet failed", ex);
            req.setAttribute("error", "Ошибка чтения данных: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            DiscountType entity = parseForm(req);
            String idStr = req.getParameter("id");
            if (idStr != null && !idStr.isBlank()) {
                entity.setId(Long.valueOf(idStr));
                repository.update(entity);
            } else {
                repository.save(entity);
            }
            resp.sendRedirect(req.getContextPath() + "/discounttype");
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("DiscountTypeServlet.doPost failed", ex);
            req.setAttribute("error", "Ошибка сохранения: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    private DiscountType parseForm(HttpServletRequest req) {
        DiscountType e = new DiscountType();
        { String v = req.getParameter("discountTypeName"); e.setDiscountTypeName(v != null ? v.trim() : null); };
        { String v = req.getParameter("discountPercent"); if (v != null && !v.isBlank()) e.setDiscountPercent(new java.math.BigDecimal(v.replace(',', '.'))); };
        { String v = req.getParameter("description"); e.setDescription(v != null ? v.trim() : null); };
        return e;
    }

    private void listAndRender(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<DiscountType> items;
        try {
            items = repository.findAll();
        } catch (DataAccessException ex) {
            items = Collections.emptyList();
        }
        req.setAttribute("items", items);
        req.getRequestDispatcher("/views/discounttype.jsp").forward(req, resp);
    }
}
