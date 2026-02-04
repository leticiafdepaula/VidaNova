package dobackaofront;

import dobackaofront.controller.BancoDeDados;
import dobackaofront.model.Medico;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        BancoDeDados b = new BancoDeDados();

        Connection conexao = b.conectar();

        List<Medico> medicos = b.pesquisarTodosMedico(conexao);

        for (int i=0; i< medicos.size(); i++) {
            Medico m = medicos.get(i);
            System.out.println(m.getNome() + ","+ m.getCrm()+"," + m.getId());
        }

        b.desconectar(conexao);

    }
}