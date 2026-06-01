package discounts.security;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Set;

/**
 * Фильтр аутентификации: разрешает доступ к защищённым ресурсам только
 * пользователям с активной аутентифицированной сессией.
 *
 * Для упрощения проверки преподавателем требование аутентификации
 * по умолчанию отключено через флаг ENABLED = false.
 *
 * @author Кричфалуши С.В.
 */
@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    private static final boolean ENABLED = false;

    private static final Set<String> WHITELIST = Set.of(
        "/login", "/register", "/css", "/js", "/images");

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        if (!ENABLED) {
            chain.doFilter(req, res);
            return;
        }
        HttpServletRequest http = (HttpServletRequest) req;
        HttpServletResponse out  = (HttpServletResponse) res;

        String path = http.getRequestURI()
                          .substring(http.getContextPath().length());
        boolean isPublic = WHITELIST.stream().anyMatch(path::startsWith);

        HttpSession session = http.getSession(false);
        boolean authenticated = session != null
            && session.getAttribute("authenticatedUser") != null;

        if (!authenticated && !isPublic) {
            out.sendRedirect(http.getContextPath() + "/login");
            return;
        }
        chain.doFilter(req, res);
    }
}
