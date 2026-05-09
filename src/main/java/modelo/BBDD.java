/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import modelo.Videojuego;

/**
 *
 * @author lluis
 */
public class BBDD {
    
    private static String datosConexion = "jdbc:mysql://localhost:3306/";
    private static String baseDatos = "javaDam";
    private static String usuario = "root";
    private static String contrasena = "";
    private Connection con;
    public BBDD(){
        try{
            con = DriverManager.getConnection(datosConexion,usuario,contrasena);
            try{
                crearBBDD();
                crearTablaSerie();
            }catch(Exception e){
                e.printStackTrace();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    private void crearBBDD() throws Exception{
        String query = "create database if not exist " + baseDatos + ";";
        Statement stmt = null;
        try{
            stmt = con.createStatement();
            stmt.executeUpdate(query);
            con = DriverManager.getConnection(datosConexion + baseDatos,usuario,contrasena);
                    
        }catch(SQLException e){
            e.printStackTrace();
        } finally {
            stmt.close();
        }
    }
    private void crearTablaSerie() throws Exception{
        String query = "create table if not exists videojuego("+ "codigo varchar(100) primary key auto_increment, " + "titulo varchar(100), " + "desarrollador varchar(100), " + "precio double);";
        Statement stmt =  null;
        try{
            stmt = con.createStatement();
            stmt.executeUpdate(query);
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            stmt.close();
        }
    }
    public void insertarSerie(String titulo,String desarrollador,double precio) throws SQLException {
        String query = "insert into serie(titulo, desarrollador, precio) " + "values('" + titulo + "', '" + desarrollador + "', " + precio + ")";
        Statement stmt = null;
        try { 
            stmt = con.createStatement();
            stmt.executeUpdate(query);
        }catch(SQLException e){
            e.printStackTrace();
        }finally {
            stmt.close();
        }
    }
    public ArrayList<Videojuego> cargarDatosSeries() throws SQLException {
    String query = "select * from videojuego";
    Statement stmt = null;
    ResultSet rs = null;
    ArrayList<Videojuego> videojuego = new ArrayList<Videojuego>();
    Videojuego v;
    try {
        stmt = con.createStatement();
        rs = stmt.executeQuery(query);
        while (rs.next()) {
           v = new Videojuego(
                    rs.getString("codigo"),
                    rs.getString("titulo"),
                    rs.getString("desarrollador"),
                    rs.getDouble("precio")
            );
            videojuego.add(v);
        }
        return videojuego;
    } catch (SQLException e) {
      
        e.printStackTrace();
    } finally {
        rs.close();
        stmt.close();
    }
        return videojuego;
        
    }
    public void eliminarVideojuego(String codigo) throws SQLException {
        String query = "delete from videojuego where codigo = " + codigo + ";";
        Statement stmt = null;
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            stmt.close();
        }
    }

    public void modificarVideojuego(String codigo, String titulo, String desarrollador, double precio) throws SQLException {
        String query = "update videojuego set titulo = '" + titulo + "', desarrollador = '" + desarrollador + "', precio = " + precio + " where codigo = " + codigo + ";";
        Statement stmt = null;
        try {
            stmt = con.createStatement();
            stmt.executeUpdate(query);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            stmt.close();
        }
    }
}

