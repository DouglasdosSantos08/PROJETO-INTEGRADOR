
package Util;
import Model.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BancoUtils {
    public static void criarTabelaUsuarios() {
        Connection conexao = ConexaoBD.getConexao();
        if(conexao != null) {
            String sql = "CREATE TABLE IFNOT EXISTS usuarios ("+
                    "id INT AUTO_INCREMENT PRIMARY KEY,"+
                    "nome VARCHAR(100), "+
                    "email VARCHAR(100), "+
                    ")";
            try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.execute();
                System.out.println("Tabela 'Usuarios' criada com sucesso");
            }catch(SQLException e) {
                System.out.println("Erro ao criar a tabela 'usuarios': "+e.getMessage()); 
                
            }finally{
                try{
                    conexao.close();
                    
                }catch(SQLException e) {
                    System.out.println("Erro ao fechar conexão: "+e.getMessage());
                }
            }
        }
        
    }
    
    
    
    
}
