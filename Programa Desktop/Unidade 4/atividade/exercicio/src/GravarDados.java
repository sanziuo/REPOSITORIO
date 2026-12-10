import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class GravarDados {
    public static void main(String[] args) {
        // -- meio de conexão (driver JDBC do MySQL) e credenciais
        String url = "jdbc:mysql://localhost:3306/academico";
        String usuario = "root";
        String senha = "123456";

        String sql = "INSERT INTO estudante (matricula, nome, curso) VALUES (?, ?, ?)";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, 12345);
            ps.setString(2, "Maria de Jesus");
            ps.setString(3, "TSI");
            ps.executeUpdate();

            System.out.println("Dados gravados com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao gravar: " + e.getMessage());
        }
    }
}