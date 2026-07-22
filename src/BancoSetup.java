import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class BancoSetup {

    public static void criarTabela() {

        // Escrevendo o comando SQL puro (exatamente como no SQLite do Python!):
        String sql = "CREATE TABLE IF NOT EXISTS produtos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome TEXT NOT NULL,"
                + "preco REAL NOT NULL,"
                + "tipo TEXT NOT NULL"
                + ");";

        // A mágica do try-with-resources: abrimos a conexão e criamos o Statement juntos:
        try (Connection Conexao = conexao.conectar();
             Statement carteiro = Conexao.createStatement()) {

            carteiro.executeUpdate(sql);
            System.out.println("🏗️ Tabela 'produtos' criada ou verificada com sucesso!");

        } catch (SQLException erro) {
            System.out.println("❌ Erro na criação da tabela: " + erro.getMessage());
        }
    }

    public static void main(String[] args) {
        criarTabela();
    }
}