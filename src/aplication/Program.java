package aplication;

import org.example.db.DB;

import java.sql.Connection;

public class Program {
    public static void main(String[] args){

        Connection conn = DB.getConnetion();

        System.out.println("Conexão realizada com sucesso!");
        System.out.println(DB.getConnetion());
        DB.closeConnection();
    }
}
