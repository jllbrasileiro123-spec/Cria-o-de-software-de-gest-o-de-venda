package com.mycompany.gestao_venda.dao.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMysqljava implements Conexao {

    private final String USUARIO = "root";
    private final String SENHA = "password";
    private final String URL ="jdbc:mysql://localhost:3306/gestao_venda1?useSSL=false&serverTimezone=UTC";
    private Connection conectar;
    
    public Connection obterConexao() throws SQLException {
       
        if(conectar == null) {
             conectar = DriverManager.getConnection(URL, USUARIO, SENHA);
        }
        return conectar;
    }
}
