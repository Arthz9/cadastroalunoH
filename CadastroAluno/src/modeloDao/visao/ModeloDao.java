
package modeloDao.visao;
import ModeloConection.ConexaoBD;
import modeloBeans.beansalunos;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ModeloDao {
     ConexaoBD conex = new ConexaoBD();
    modeloBeans.beansalunos mod = new beansalunos();
    
    public void Salvar(beansalunos mod){
         conex.conexao();
         try {
            PreparedStatement pst = conex.con.prepareStatement
("insert into cadastroaluno(Cod_aluno,Nome_aluno,Endereco_aluno,Celular_aluno,Data_aluno, Email_aluno, Pesquisar_aluno) "
        + "values (?,?,?,?,?,?,?)");
            pst.setInt        (1,mod.getCod_aluno());
            pst.setString     (2,mod.getNome_aluno());
            pst.setString        (3,mod.getEndereco_aluno());
            pst.setString(4,mod.getCelular_aluno());
            pst.setString     (5,mod.getData_aluno()); 
            pst.setString   (6,mod.getEmail_aluno());
            pst.setString   (7,mod.getPesquisar_aluno());
            
            pst.execute();
            JOptionPane.showMessageDialog(null, "Dados Inserido com Sucesso!");
            
             } catch (SQLException ex) {
             JOptionPane.showMessageDialog(null, "Erro ao cadastrar Aluno:\nErro:" 
                     +ex.getMessage());
        }     
           conex.desconectar();
    }
    
           public void Editar(beansalunos mod){
          conex.conexao();
        try {
            PreparedStatement pst = conex.con.prepareStatement
  ("update cadastroaluno set    Nome_aluno=?,Pesquisar_aluno=?,Endereco_aluno=?,Celular_aluno=?, Data_aluno=?,Email_aluno=?, where Cod_aluno=?");
            
            pst.setString  (1, mod.getNome_aluno());
            pst.setString     (2, mod.getEndereco_aluno());
            pst.setString(3, mod.getCelular_aluno());
            pst.setString  (4, mod.getData_aluno());
            pst.setInt     (5, mod.getCod_aluno());
            pst.setString   (6, mod.getEmail_aluno());
            pst.setString   (7, mod.getPesquisar_aluno());
            pst.execute();
            JOptionPane.showMessageDialog(null, "Dados Alterado com sucesso!");
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro na Alteração!\nErro:" +ex);
        }
          conex.desconectar();
           
           }
          public void Excluir(beansalunos mod){
       
       conex.conexao();
        try {
            PreparedStatement pst = conex.con.prepareStatement
         ("delete  from cadastroaluno where Cod_aluno=?");
            pst.setInt(1, mod.getCod_aluno());
            pst.execute();
            JOptionPane.showMessageDialog(null, "Dados Excluidos com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir Dados");
        }
       
}
          public  beansalunos buscaMedico(beansalunos mod){
      
          conex.conexao();
          conex.executaSql("select * from cadastroaluno where Nome_aluno like'%" +mod.getPesquisar_aluno()+"%'");
        try {
            conex.rs.first();
            mod.setCod_aluno(conex.rs.getInt("cod_aluno"));
            mod.setNome_aluno(conex.rs.getString("nome_aluno"));
            mod.SetEndereco_aluno(conex.rs.getString("Endereco_aluno"));
            mod.SetCelular_aluno(conex.rs.getString("Celular_aluno"));
            mod.SetEmail_aluno(conex.rs.getString("Email_aluno"));
            mod.SetData_aluno(conex.rs.getString("Data_aluno"));
            mod.setPesquisar_aluno(conex.rs.getString("Pesquisar_aluno"));
            
            } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao Buscar Aluno!\nErro:"+ex);
        }
          
          conex.desconectar();
        return mod;
      
      }
      
      public void Salvarmedicoap(beansalunos mod){
        
         conex.conexao();
         try {
            PreparedStatement pst = conex.con.prepareStatement
("insert into medicos (Cod_aluno,Nome_aluno,Endereco_aluno,Celular_aluno,Email_aluno,Data_aluno,Pesquisar_aluno) values (?,?,?,?,?,?,?)");
            pst.setInt        (1,mod.getCod_aluno());
            pst.setString     (2,mod.getNome_aluno());
            pst.setString       (3,mod.getEndereco_aluno());
            pst.setString(4,mod.getCelular_aluno());
            pst.setString     (5,mod.getEmail_aluno());  
            pst.setString   (6,mod.getData_aluno());
            pst.setString   (7,mod.getPesquisar_aluno());
            
            pst.execute();
            JOptionPane.showMessageDialog(null, "Dados Inserido com Sucesso!");
            
             } catch (SQLException ex) {
             JOptionPane.showMessageDialog(null, "Erro ao cadastrar Aluno:\nErro:" +ex.getMessage());
        }     
        
           conex.desconectar();
    }

    public void buscaMedico() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
          
  }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
 


     
      
      
      
    





