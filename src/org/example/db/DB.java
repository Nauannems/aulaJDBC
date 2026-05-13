package org.example.db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class DB {

    public static Connection conn = null; // conn e for igual a nula significa que nao tem coneçao

    public static Connection getConnetion(){ // o connection so pode se conectado pelo sql, pq se conecta por outro da erro
        if(conn == null){
            try{
               Properties props = loardProperties(); // abre a variavel

               String url = props.getProperty("dburl");

               conn = DriverManager.getConnection(url, props); // conecta o banco de dados

            }catch (SQLException e ){
                throw new DbException(e.getMessage());
            }
        }
        return conn; // o tipo de classe que retorna
    }

    public static void closeConnection(){ // fecha coneçao
        if(conn != null){
            try {
                conn.close(); //prescisa ser tratado as exercoes
            }catch (SQLException e){
                throw new DbException(e.getMessage());
            }

        }

    }


    public static Properties loardProperties(){

        try(FileInputStream fs = new FileInputStream("db.properties")){
            Properties props = new Properties();

            props.load(fs);

            return props; // ele retona o tipo props, e um tipo de referencia do proprio java
        }catch (IOException e){
            throw new DbException(e.getMessage());
        }
    }

     public static void closeStatement(Statement st){
        if(st != null){
            try {
                st.close();
            }catch (SQLException e){
                throw new DbException(e.getMessage());
            }
        }

     }
    public static void closeResultSet(ResultSet rs){
        if(rs != null){
            try {
                rs.close();
            }catch (SQLException e){
                throw new DbException(e.getMessage());
            }
        }
    }





}
