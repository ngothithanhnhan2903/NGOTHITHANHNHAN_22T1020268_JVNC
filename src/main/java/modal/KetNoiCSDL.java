package modal;

import java.sql.Connection;
import java.sql.DriverManager;

public class KetNoiCSDL {
	public Connection cn;
	public void ketnoi() throws Exception{
	   Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
	   cn= DriverManager.getConnection("jdbc:sqlserver://DESKTOP-3LHVQV4\\SQLEXPRESS:1433;databaseName=NgoThiThanhNhan_22T1020268;user=sa; password=123456;encrypt=true;trustServerCertificate=true;");
	   System.out.println("Da ket noi");
	}
}
