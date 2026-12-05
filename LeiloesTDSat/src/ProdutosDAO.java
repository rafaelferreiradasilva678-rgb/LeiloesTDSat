
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {

    public boolean cadastrarProduto(ProdutosDTO produto) {

        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {
                prep.setString(1, produto.getNome());
                prep.setInt(2, produto.getValor());
                prep.setString(3, produto.getStatus());

                return prep.executeUpdate() > 0;
            }

        } catch (SQLException erro) {
            erro.printStackTrace();
            return false;
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return listagem;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql);
                 ResultSet resultado = prep.executeQuery()) {

                while (resultado.next()) {

                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(resultado.getInt("id"));
                    produto.setNome(resultado.getString("nome"));
                    produto.setValor(resultado.getInt("valor"));
                    produto.setStatus(resultado.getString("status"));

                    listagem.add(produto);
                }
            }

        } catch (SQLException erro) {
            erro.printStackTrace();
        }

        return listagem;
    }
        public boolean venderProduto(int id) {

        String sql = "UPDATE produtos SET status = ? WHERE id = ?";

        try (Connection conn = new conectaDAO().connectDB()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement prep = conn.prepareStatement(sql)) {

                prep.setString(1, "Vendido");
                prep.setInt(2, id);

                return prep.executeUpdate() > 0;
            }

        } catch (SQLException erro) {
            erro.printStackTrace();
            return false;
        }
    }
        
        
public ArrayList<ProdutosDTO> listarProdutosVendidos() {

    ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = ? ORDER BY id";

    try (Connection conn = new conectaDAO().connectDB()) {

        if (conn == null) {
            return listagem;
        }

        try (PreparedStatement prep = conn.prepareStatement(sql)) {

            prep.setString(1, "Vendido");

            try (ResultSet resultado = prep.executeQuery()) {

                while (resultado.next()) {

                    ProdutosDTO produto = new ProdutosDTO();

                    produto.setId(resultado.getInt("id"));
                    produto.setNome(resultado.getString("nome"));
                    produto.setValor(resultado.getInt("valor"));
                    produto.setStatus(resultado.getString("status"));

                    listagem.add(produto);
                }
            }
        }

    } catch (SQLException erro) {
        erro.printStackTrace();
    }

    return listagem;
}

}


