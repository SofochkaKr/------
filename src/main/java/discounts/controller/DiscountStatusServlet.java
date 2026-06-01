package discounts.controller;

import discounts.entity.DiscountStatus;
import discounts.exception.DataAccessException;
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
 * Сервлет-контроллер раздела «Статусы скидок».
 * Поддерживает CRUD-операции по адресу /discountstatus.
 *
 * @author Кричфалуши С.В.
 */
@WebServlet("/discountstatus")
public class DiscountStatusServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DiscountStatusRepository repository = new DiscountStatusRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        String idStr  = req.getParameter("id");
        try {
            if ("delete".equals(action) && idStr != null) {
                repository.delete(Long.valueOf(idStr));
                resp.sendRedirect(req.getContextPath() + "/discountstatus");
                return;
            }
            if ("edit".equals(action) && idStr != null) {
                repository.findById(Long.valueOf(idStr))
                          .ifPresent(e -> req.setAttribute("edit", e));
            }
            listAndRender(req, resp);
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("DiscountStatusServlet.doGet failed", ex);
            req.setAttribute("error", "Ошибка чтения данных: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            DiscountStatus entity = parseForm(req);
            String idStr = req.getParameter("id");
            if (idStr != null && !idStr.isBlank()) {
                entity.setId(Long.valueOf(idStr));
                repository.update(entity);
            } else {
                repository.save(entity);
            }
            resp.sendRedirect(req.getContextPath() + "/discountstatus");
        } catch (DataAccessException | NumberFormatException ex) {
            getServletContext().log("DiscountStatusServlet.doPost failed", ex);
            req.setAttribute("error", "Ошибка сохранения: " + ex.getMessage());
            listAndRender(req, resp);
        }
    }

    private DiscountStatus parseForm(HttpServletRequest req) {
        DiscountStatus e = new DiscountStatus();
        { String v = req.getParameter("discountStatusName"); e.setDiscountStatusName(v != null ? v.trim() : null); };
        return e;
    }

    private void listAndRender(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<DiscountStatus> items;
        try {
            items = repository.findAll();
        } catch (DataAccessException ex) {
            items = Collections.emptyList();
        }
        req.setAttribute("items", items);
        req.getRequestDispatcher("/views/discountstatus.jsp").forward(req, resp);
    }
}
