package br.edu.ifto.web.dao;
import br.edu.ifto.web.model.Usuario; import java.sql.*;
public class UsuarioDAO {
 public Usuario autenticar(String email,String senha){
  String sql="SELECT id,nome,email FROM usuario WHERE email=? AND senha=? AND ativo=TRUE";
  try(Connection c=new ConnectionFactory().getConnection(); PreparedStatement p=c.prepareStatement(sql)){
   p.setString(1,email); p.setString(2,senha); try(ResultSet r=p.executeQuery()){
    if(!r.next()) return null; Usuario u=new Usuario(); u.setId(r.getInt("id")); u.setNome(r.getString("nome")); u.setEmail(r.getString("email")); return u;
   }
  }catch(SQLException e){throw new RuntimeException("Erro ao autenticar usuário",e);}
 }
}
