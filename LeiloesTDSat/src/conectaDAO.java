import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {

        Connection conn = null;
        String senha = System.getenv("LEILOES_DB_PASSWORD");

        if (senha == null || senha.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Senha do banco não configurada no Windows!");
            return null;
        }

        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/uc11?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                senha
            );

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null,
                "Erro na conexão com o banco: " + erro.getMessage());
        }

        return conn;
    }
}