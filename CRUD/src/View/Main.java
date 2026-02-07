
package View;

// MVC -- CONCEITO DE PADRÃO DE ARQUITETURA

import Controller.UsuarioController;
import Util.BancoUtils;
import java.util.Scanner;

// MODEL - RECEBE AS INFORMAÇÕES, DADOS 
// VIEW -
// CONTROLLER -


public class Main { // CREATE READ UPDATE DELETE

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
  UsuarioController controller = new UsuarioController();
  
   BancoUtils.criarTabelaUsuarios();
  
  int op = -1;
  while(op != 0) {
      System.out.println("- MENU CRUD DE USUÁRIOS");
      System.out.println("1. Inserir Usuário");
      System.out.println("2. Atualizar Usuário");
      System.out.println("3. Deletar Usuário");
      System.out.println("4. Consultar Usuário");
      System.out.println("0. Sair");
      System.out.println("Escolha uma opção: ");
      op = sc.nextInt();
      
      switch (op) {
          case 1:
              System.out.println("Nome: ");
              String nomeInserir = sc.nextLine();
              System.out.println("Email: ");
              String emailinserir = sc.nextLine();
             //  controller.atualizarUsuario(nomeInserir, emailinserir);
              break;
              
          case 2:
              System.out.println("Nome do Usúario para deletar: ");
              String nomedeletar = sc.nextLine();
              controller.atualizarUsuario(nomeAtualizar, novoEmail);
              break;
              
          case 3:
              System.out.println("Nome do Usuário para deletar: ");
              String nomeDeletar = sc.nextLine();
              controller.deletarUsuario(nomeDeletar);
              
          case 4:
              List<Usuarios> usuarios = controller.listarUsuarios();
              if(usuarios.isEmpty()) {
                  System.out.println("Nenhum Usuario cadastrado!");
               
              }else{
                  System.out.println("- Lista de Usuarios - ");
                  for (usuario u : usuario) {
                      System.out.println(u);
                      
                  }
              }
              break;
          case 0:
              System.out.println("Encerrando o Programa . . .");
              break;
          default:
              System.out.println("Opção inválida.");
              
              
      }
      
      
      
      
  } 
  
  
  
  
        
    }
    
}
