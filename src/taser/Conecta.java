package taser;
import java.sql.Connection;
import java.sql.DriverManager;
public class Conecta {
    Connection conectar = null;
    public Connection conexion(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar=(Connection)
            DriverManager.getConnection("jdbc:mysql://localhost:/TASER","root","");
        }catch(Exception e){
            System.out.print(e.getMessage());
        }
        return conectar;
    }
}