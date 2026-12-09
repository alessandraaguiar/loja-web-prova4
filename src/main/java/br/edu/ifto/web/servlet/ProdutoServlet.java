package br.edu.ifto.web.servlet;
import br.edu.ifto.web.dao.ProdutoDAO;import javax.servlet.*;import javax.servlet.http.*;import javax.servlet.annotation.*;import java.io.*;
@WebServlet("/produtos") public class ProdutoServlet extends HttpServlet{protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.setAttribute("produtos",new ProdutoDAO().listarAtivos());q.getRequestDispatcher("/WEB-INF/views/produtos.jsp").forward(q,p);}}
