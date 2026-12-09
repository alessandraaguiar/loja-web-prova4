
package br.edu.ifto.web.listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import br.edu.ifto.web.dao.ConnectionFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;

@WebListener
public class AplicacaoListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        // Registra a data e hora de inicialização
        event.getServletContext().setAttribute(
            "inicioAplicacao", new Date()
        );

        // Testa conexão com PostgreSQL
        try (Connection con =
                new ConnectionFactory().getConnection()) {

            System.out.println(
                "Conexão com PostgreSQL realizada com sucesso!"
            );

        } catch (SQLException e) {

            System.err.println(
                "Erro ao conectar com PostgreSQL: "
                + e.getMessage()
            );
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        System.out.println("Aplicação encerrada.");
    }
}
