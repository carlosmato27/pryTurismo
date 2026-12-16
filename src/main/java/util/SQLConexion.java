package util;
import java.sql.*;
public class SQLConexion
 { 
public static Connection getConexion(){ 
Connection con = null;
 try { Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver"); 
String url ="jdbc:sqlserver://localhost;database=base"; 
String usr = "sa"; 
String psw = "sql"; 
con = DriverManager.getConnection(url,usr,psw); 
     System.out.println("ok ");
 
 } 
catch (ClassNotFoundException ex) { System.out.println("No hay Driver!!"); } 
catch (SQLException ex) 
{ System.out.println("Error con la BD"); }
 return con;
}
/*

     Connection cn = null;

      SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("DESKTOP-JR5I32V"); // Dirección del servidor
        ds.setPortNumber(1433);        // Puerto del servidor (1433 es el predeterminado)
        ds.setDatabaseName("bdventas"); // Nombre de la base de datos
        ds.setUser("sa");     // Usuario de la base de datos
        ds.setPassword("moreno"); // Contraseña del usuario

        try {
               cn = ds.getConnection();
               System.out.println("Conexion ok"); 
                }catch(Exception ex){
                    System.out.println(" error "+ex.getMessage());
                 }
        
        return cn;


*/

 } 