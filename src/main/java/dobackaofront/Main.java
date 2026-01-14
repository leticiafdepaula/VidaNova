package dobackaofront;

import dobackaofront.controller.BancoDeDados;
import dobackaofront.model.Medico;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        BancoDeDados b = new BancoDeDados();

        Connection conexao = b.conectar();

        Medico medico = new Medico("Gabriel Andrade","1015");

        medico.setId(5);
        b.atualizar(medico, conexao);
        //b.adicionar(medico, conexao);

        b.desconectar(conexao);

    }
}