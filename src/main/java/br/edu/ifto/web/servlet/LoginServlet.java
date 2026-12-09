package br.edu.ifto.web.servlet;
import br.edu.ifto.web.dao.UsuarioDAO;import br.edu.ifto.web.model.Usuario;import javax.servlet.*;import javax.servlet.http.*;import javax.servlet.annotation.*;import java.io.*;
@WebServlet("/login") public class LoginServlet extends HttpServlet{
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(q,p);}
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.setCharacterEncoding("UTF-8");Usuario u=new UsuarioDAO().autenticar(q.getParameter("email"),q.getParameter("senha"));if(u!=null){HttpSession s=q.getSession();s.setAttribute("usuarioLogado",u);p.sendRedirect(q.getContextPath()+"/produtos");}else{q.setAttribute("erro","E-mail ou senha inválidos.");doGet(q,p);}}
}
