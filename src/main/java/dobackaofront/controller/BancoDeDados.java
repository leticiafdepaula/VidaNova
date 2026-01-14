package dobackaofront.controller;

import dobackaofront.model.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BancoDeDados {
    private  String usuario;
    private  String senha;
    private  String url;

    public BancoDeDados() {
    }

    public Connection conectar() {
            usuario = "root";
            senha = "root";
            url = "jdbc:mysql://localhost:3306/vidanova";

        Connection conectado = null;
        try {
            conectado = DriverManager.getConnection(url,senha,usuario);
            System.out.println("Banco de dados conectado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Não é possivel conectar ao banco com essas informações!");
        }
        return conectado;
    }

    public void desconectar(Connection conexao) throws SQLException {
        conexao.close();
    }

    public void adicionar(Medico medico, Connection conexao) {
        String sql = "insert into medico(nome,crm) values(?,?)";
        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getCrm());

            int linhasAfetadas = stmt.executeUpdate();
            if(linhasAfetadas > 0) {
                System.out.println("Medico foi cadastrado com sucesso!");
            }

            stmt.close();
            conexao.close();
        }catch (SQLException e) {
            System.out.println("Erro ao tentar adicionar o medico no banco de dados");
        }
    }

    public void atualizar(Medico medico, Connection conexao) {
        String sql = "UPDATE medico SET nome = ?, CRM = ? where id = ?";
        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, medico.getNome());
            stmt.setString(2, medico.getCrm());
            stmt.setInt(3, medico.getId());

            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Medico foi atualizado com sucesso!");
            } else {
                System.out.println("Nnheum Medico foi encontrado com ID informado!");
            }

        } catch(SQLException e) {
            System.out.println("Aconteceu um erro ao tentar atualizar o medico no banco de dados");
            e.printStackTrace();
        }
    }

    public void adicionar(Paciente paciente, Connection conexao) {

    }
    public void adicionar(Endereco endereco, Connection conexao) {

    }
    public void adicionar(Telefone telefone, Connection conexao) {

    }
    public void adicionar(Atendimento atendimento, Connection conexao) {

    }
}