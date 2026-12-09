package br.edu.ifto.web.model;
import java.math.BigDecimal;
public class Produto {
 private int id; private String nome,descricao; private BigDecimal preco;
 public int getId(){return id;} public void setId(int v){id=v;}
 public String getNome(){return nome;} public void setNome(String v){nome=v;}
 public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
 public BigDecimal getPreco(){return preco;} public void setPreco(BigDecimal v){preco=v;}
}
