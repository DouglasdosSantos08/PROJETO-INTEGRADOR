
package Model.dao;
import Model.ConexaoBD;
import Model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class dao {
    
    public void inserirUsuario(String nome, String email) {
        Connection conexao = ConexaoBD.getConexao();
        if (conexao != null) {
            String sql = "INSERT INTO usuario (nome,email) VALUES (?,?)";
            try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setString(1,nome);
                stmt.setString(2,email);
                stmt.executeUpdate();
                System.out.println("Usuário inserido com sucesso!");
            }catch(SQLException e){
                System.out.println("Erro ao inserir o usuário: "+e.getMessage());
            }finally{
            try{
                conexao.close();
                
            }catch(SQLException e) {
                System.out.println("Erro ao fechar conexão: "+e.getMessage());
            }
                
                
            }
            
            
            
        }
    }


public void atualizarUsuario(String nome, String novoEmail) {
    Connection conexao = ConexaoBD.getConexao();
    if(conexao != null) {
        String sql = "UPDATE usuarios SET email = ? WHERE nome = ?";   
            try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setString(1,novoEmail);
                stmt.setString(2,nome);
                stmt.executeUpdate();
                System.out.println("Usuário inserido com sucesso!");
            }catch(SQLException e){
                System.out.println("Erro ao inserir o usuário: "+ e.getMessage());
            }finally{
            try{
                conexao.close();
                
            }catch(SQLException e) {
                System.out.println("Erro ao fechar conexão: "+ e.getMessage());
            }
                
                
            }
        }
}
    public void deletarUsuario(String nome) {
          Connection conexao = ConexaoBD.getConexao();
    if(conexao != null) {
        String sql = "DELETE usuarios SET email = ? WHERE nome = ?";   
            try(PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setString(1,nome);
                stmt.executeUpdate();
                System.out.println("Usuário inserido com sucesso!");
            }catch(SQLException e){
                System.out.println("Erro ao inserir o usuário: "+ e.getMessage());
            }finally{
            try{
                conexao.close();
                
            }catch(SQLException e) {
                System.out.println("Erro ao fechar conexão: " +e.getMessage());
            }
          }
       }
    
    }

    public void consultar() {
        
         Connection conexao = ConexaoBD.getConexao();
    if(conexao != null) {
        String sql = "SELECT * FROM usuarios";
            try(PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                System.out.println("Lista de Usuários: ");
                while(rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String email = rs.getString("email");
                    System.out.println("ID: "+id+", Nome: "+nome+", Email: "+email);
                }                
            }catch(SQLException e){
                System.out.println("Erro ao deletar o usuário: "+ e.getMessage());
            }finally{
            try{
                conexao.close();
                
            }catch(SQLException e) {
                System.out.println("Erro ao fechar conexão: " +e.getMessage());
            }
          }
       }
        
        
        
    }
    
    public List<Usuario> listaUsuarios() {
        List<Usuario> usuarioS = new ArrayList<>();
        Connection conexao = ConexaoBD.getConexao();
        
        if(conexao != null) {
         String sql = "SELECT * FROM usuarios";
            try(PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
                System.out.println("Lista de Usuários: ");
                while(rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("ID"));
                    usuario.setNome(rs.getString("nome"));
                      usuario.setEmail(rs.getString("email"));
                    usuarios.add(usuario);
                    
                }
                
                  }catch(SQLException e){
                System.out.println("Erro ao deletar o usuário: "+ e.getMessage());
            }finally{
            try{
                conexao.close();
                
            }catch(SQLException e) {
                System.out.println("Erro ao fechar conexão: " +e.getMessage());
            }
          }

            
            
    }
    

    
        
        
    
    
 
    

