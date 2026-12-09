
package br.edu.ifto.web.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AutenticacaoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI()
                .substring(req.getContextPath().length());

        // Recursos públicos
        if (uri.equals("/") ||
            uri.equals("/login") ||
            uri.startsWith("/assets/")) {

            chain.doFilter(request, response);
            return;
        }

        // Verifica autenticação sem criar sessão
        HttpSession sessao = req.getSession(false);

        if (sessao != null &&
            sessao.getAttribute("usuarioLogado") != null) {

            chain.doFilter(request, response);

        } else {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
