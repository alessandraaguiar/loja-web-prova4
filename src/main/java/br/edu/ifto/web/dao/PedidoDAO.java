package br.edu.ifto.web.dao;
import java.sql.*; import java.math.BigDecimal; import java.util.Map; import br.edu.ifto.web.model.Produto;
public class PedidoDAO {
 public int salvar(int usuarioId, Map<Integer,Integer> carrinho, ProdutoDAO produtos){
  if(carrinho==null||carrinho.isEmpty()) throw new IllegalArgumentException("Carrinho vazio.");
  try(Connection c=new ConnectionFactory().getConnection()){
   c.setAutoCommit(false);
   try{
    BigDecimal total=BigDecimal.ZERO;
    for(Map.Entry<Integer,Integer> e:carrinho.entrySet()){Produto p=produtos.buscar(e.getKey());if(p==null)throw new SQLException("Produto indisponível.");total=total.add(p.getPreco().multiply(BigDecimal.valueOf(e.getValue())));}
    int pedidoId;
    try(PreparedStatement ps=c.prepareStatement("INSERT INTO pedido(usuario_id,total) VALUES(?,?)",Statement.RETURN_GENERATED_KEYS)){
     ps.setInt(1,usuarioId);ps.setBigDecimal(2,total);ps.executeUpdate();try(ResultSet rs=ps.getGeneratedKeys()){rs.next();pedidoId=rs.getInt(1);}
    }
    try(PreparedStatement ps=c.prepareStatement("INSERT INTO pedido_item(pedido_id,produto_id,quantidade,preco_unitario) VALUES(?,?,?,?)")){
     for(Map.Entry<Integer,Integer> e:carrinho.entrySet()){Produto p=produtos.buscar(e.getKey());ps.setInt(1,pedidoId);ps.setInt(2,p.getId());ps.setInt(3,e.getValue());ps.setBigDecimal(4,p.getPreco());ps.addBatch();}ps.executeBatch();
    }
    c.commit();return pedidoId;
   }catch(Exception e){c.rollback();throw e;}
  }catch(Exception e){throw new RuntimeException("Não foi possível gravar o pedido: "+e.getMessage(),e);}
 }
}
