/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package appkasir;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author utmpp
 */
public class Koneksi {
     private static final String URL = "jdbc:mysql://localhost:3306/utmj_kasir?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "utmj";
    
    public static Connection getKoneksi() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi Berhasil");
        } catch(ClassNotFoundException e) {
            System.out.println("Driver MySQL JDBC tidak ada: " + e.getMessage());
        } catch(SQLException e) {
            System.out.println("Koneksi ke Kasir Gagal: " + e.getMessage());
        }
        return conn;
        }
    
     public static void main(String[] args) {
        getKoneksi();
     }
}
