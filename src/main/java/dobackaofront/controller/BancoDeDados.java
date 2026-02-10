package dobackaofront.controller;

import dobackaofront.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
                System.out.println("Nenhum Medico foi encontrado com ID informado!");
            }
        } catch(SQLException e) {
            System.out.println("Aconteceu um erro ao tentar atualizar o medico no banco de dados");
            e.printStackTrace();
        }
    }

    public List<Medico> pesquisarTodosMedico(Connection conexao) {
        List<Medico> medicos = new ArrayList<>();
        String sql = "select id, nome, crm from medico";
        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Medico medico = new Medico();
                medico.setId(rs.getInt("id"));
                medico.setNome(rs.getString("Nome"));
                medico.setCrm(rs.getString("crm"));
                medicos.add(medico);
            }
            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println("Erro ao buscar os cadastros dos medico!");
            e.printStackTrace();
        }
        return medicos;
    }

    public void deletarMedico(int id, Connection conexao) {
        String sql = "delete from medico where id = ?";

        try {
            PreparedStatement stmt =  conexao.prepareStatement(sql);
            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Medico foi deletado com sucesso!");
            } else {
                System.out.println(" Nenhum medico encontrado com ID fornecido");
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Não foi possivel deletarMedico pelo ID");
            e.printStackTrace();
        }
    }

    public void deletarMedico(String crm, Connection conexao) {
        String sql = "delete from medico where crm = ?";

        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, crm);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Medico foi deletado com sucesso!");
            } else {
                System.out.println(" Nenhum medico encontrado com crm fornecido");
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Não foi possivel deletarMedico pelo crm");
            e.printStackTrace();
        }
    }

    public Medico pesquisarMedico(String crm, Connection conexao) {
        String sql = "select id,nome,crm from medico where crm = ?";
        Medico medico = medico = new Medico();
        try {
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, crm);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String crm2 = rs.getString("crm");
                medico.setId(id);
                medico.setNome(nome);
                medico.setCrm(crm2);
            }
            rs.close();
            stmt.close();


        } catch (SQLException e) {
            System.out.println("Erro ao pesquisar o medico pelo CRM: " + e.getMessage());
            e.printStackTrace();
        }
        return medico;
    }

    public void adicionar(Paciente paciente, Endereco endereco, Telefone telefone, Connection conexao) {
        String sql = "insert into paciente(nome,cpf) values(?,?)";
        try {
            PreparedStatement stmtPaciente = conexao.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            stmtPaciente.setString(1, paciente.getNome());
            stmtPaciente.setString(2, paciente.getCpf());

            stmtPaciente.executeUpdate();

            ResultSet rsPaciente = stmtPaciente.getGeneratedKeys();
            int pacienteID = 0;
            if (rsPaciente.next()) {
                pacienteID = rsPaciente.getInt(1);
            }
            rsPaciente.close();
            stmtPaciente.close();

        } catch (SQLException e) {
            System.out.println("Não foi possivel inserir o paciente no banco de dados!");
        }

    }
    public void adicionar(Endereco endereco, Connection conexao) {

    }
    public void adicionar(Telefone telefone, Connection conexao) {

    }
    public void adicionar(Atendimento atendimento, Connection conexao) {

    }
}