
package br.edu.ifto.web.listener;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import javax.servlet.ServletContext;

public class SessoesListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent event) {

        ServletContext contexto =
                event.getSession().getServletContext();

        synchronized (contexto) {

            Integer total = (Integer)
                    contexto.getAttribute("sessoesAtivas");

            if (total == null) {
                total = 0;
            }

            contexto.setAttribute("sessoesAtivas", total + 1);
        }

        System.out.println("Nova sessão criada.");
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {

        ServletContext contexto =
                event.getSession().getServletContext();

        synchronized (contexto) {

            Integer total = (Integer)
                    contexto.getAttribute("sessoesAtivas");

            if (total == null) {
                total = 0;
            }

            contexto.setAttribute(
                    "sessoesAtivas",
                    Math.max(0, total - 1)
            );
        }

        System.out.println("Sessão encerrada.");
    }
}
