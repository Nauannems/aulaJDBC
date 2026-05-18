package aplication;

import com.mysql.cj.x.protobuf.MysqlxPrepare;
import org.example.db.DB;

import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Program {
    public static void main(String[] args){

        Connection conn = null;
        Statement st = null;
        ResultSet rs =  null;

        try{
            conn = DB.getConnetion(); // chama para fazer a conexao e armazena o objeto
            st = conn.createStatement(); // conn e um metodo que esta dentro do conection e vai pega e prepara para uma consulta no banco de dados //  crate criou a conexao/criou a estrada
            rs = st.executeQuery("select * from seller"); // ele armazena o resultado da consulta/ vai exercuta a consulta e da o resultado
            while (rs.next()){ // ele vai pecorre o resultado
                System.out.println(rs.getInt("id") + "-" + rs.getString("Name") + " - " + rs.getString("Email") + " - " + rs.getDate("BirthDate") + " - " + rs.getInt("BaseSalary") + " - " + rs.getInt("DepartmentId") );
            }

        } catch (SQLException e) { // so vai se chamdo se tive erro
            e.printStackTrace();
        }
        finally {
           DB.closeStatement(st); // facha a conexao
           DB.closeResultSet(rs);
           //DB.closeConnection();
        }

        System.out.println("---------------------------------------------------------------");

        PreparedStatement ps = null;

        SimpleDateFormat niversario = new SimpleDateFormat("dd/MM/yyyy");

        try {
                ps = conn.prepareStatement("INSERT INTO seller " + "(Name, Email, BirthDate, BaseSalary, DepartmentId)" + "VALUES" + "(?, ?, ?, ?, ?)");

                ps.setString(1,"Ana");
                ps.setString(2,"seila@gmail.com");
                ps.setDate(3,new java.sql.Date(niversario.parse("30/07/2009" ).getTime()));
                ps.setDouble(4, 2000.0);
                ps.setInt(5, 4);

                int linhasAfetadas = ps.executeUpdate();
            System.out.println("Finalizada!");
                ps.executeUpdate();

            } catch(SQLException | ParseException e) {
            e.printStackTrace();
        }finally {
            DB.closeStatement(st);
            }



    }
}
