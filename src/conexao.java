import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class conexao {
    public static Connection conectar() {
        String url = "jdbc:sqlite:banco_ecommerce.db";
        Connection conexao = null;
        try {
            conexao = DriverManager.getConnection(url);
            System.out.println("Funcionou");
        } catch (SQLException erro){
            System.out.println("Deu ruim!");
        }
        return conexao;
    }
    public static void main(String[] args){
        conectar();
    }
}
