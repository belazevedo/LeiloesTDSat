/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    ArrayList<ProdutosDTO> listagemVendas = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
        conn = new conectaDAO().connectDB();
        
        try {
            String sql;
                sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
            
        prep = conn.prepareStatement(sql);

            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            
            JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso.");
            
        prep.executeUpdate();       
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Produto não cadastrado. Erro: " + ex.getMessage());
        }
        
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
         conn = new conectaDAO().connectDB();
         String [] colunas = {"ID", "Nome", "Valor", "Status"};
         String select = "SELECT * FROM produtos";
     
            try {
                prep = conn.prepareStatement(select);
                resultset = prep.executeQuery();
                
                while (resultset.next()){
                    int id = resultset.getInt("id");
                    String nome = resultset.getString("nome");
                    int valor = resultset.getInt("valor");
                    String status = resultset.getString("status");
                    
                    ProdutosDTO produto = new ProdutosDTO();
                    
                    produto.setId(id);
                    produto.setNome(nome);
                    produto.setValor(valor);
                    produto.setStatus(status);
                    
                    listagem.add(produto);
                }   
            } catch (SQLException ex) {
                System.out.println("Erro: " + ex.getMessage());
            }                      
        return listagem;
    }
    
    public void venderProduto(int id){
        conn = new conectaDAO().connectDB();
        String [] colunas = {"ID", "Nome", "Valor", "Status"};
        String update = "UPDATE produtos SET status = ? WHERE id = ?"; 
        
        try {
            prep = conn.prepareStatement(update);
            
            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            prep.executeUpdate();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }
    
     
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){
        conn = new conectaDAO().connectDB();
        String [] colunas = {"ID", "Nome", "Valor", "Status"};
        String select = "SELECT * FROM produtos WHERE status = ?";
     
            try {
                prep = conn.prepareStatement(select);  
                prep.setString(1, "Vendido");                
                resultset = prep.executeQuery();
                
                while(resultset.next()){
                    int id = resultset.getInt("id");
                    String nome = resultset.getString("nome");
                    int valor = resultset.getInt("valor");
                    String status = resultset.getString("status");
                    
                    ProdutosDTO venda = new ProdutosDTO();
                    
                    venda.setId(id);
                    venda.setNome(nome);
                    venda.setValor(valor);
                    venda.setStatus(status);
                    
                    listagemVendas.add(venda);
                }
                    
            } catch (SQLException ex) {
                    System.out.println("Erro: " + ex.getMessage());
            }            
        return listagemVendas;
    }
    
}

