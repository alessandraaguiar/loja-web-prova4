
package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    public List<Produto> listarAtivos() {

        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT id, nome, descricao, preco " +
                     "FROM produto WHERE ativo = TRUE ORDER BY nome";

        try (Connection c = new ConnectionFactory().getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet r = p.executeQuery()) {

            while (r.next()) {

                Produto x = new Produto();

                x.setId(r.getInt("id"));
                x.setNome(r.getString("nome"));
                x.setDescricao(r.getString("descricao"));
                x.setPreco(r.getBigDecimal("preco"));

                lista.add(x);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos", e);
        }

        return lista;
    }

    public Produto buscar(int id) {

        String sql = "SELECT id, nome, descricao, preco " +
                     "FROM produto WHERE id = ? AND ativo = TRUE";

        try (Connection c = new ConnectionFactory().getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            try (ResultSet r = p.executeQuery()) {

                if (!r.next()) {
                    return null;
                }

                Produto x = new Produto();

                x.setId(r.getInt("id"));
                x.setNome(r.getString("nome"));
                x.setDescricao(r.getString("descricao"));
                x.setPreco(r.getBigDecimal("preco"));

                return x;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto", e);
        }
    }
}
