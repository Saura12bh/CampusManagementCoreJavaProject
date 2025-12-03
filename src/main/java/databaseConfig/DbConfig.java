package databaseConfig;
import java.io.FileInputStream;
import java.sql.*;
import java.util.Properties;
public class DbConfig {
	//ha class jithe extends hoyl tithe he sagle automatic yetil
		protected Connection con;
		protected Statement st;
		protected PreparedStatement ps;
		protected ResultSet rs;
		public DbConfig()
		{
			try {
				FileInputStream f=new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\campusManagementSystem\\src\\main\\resources\\config.properties");
				Properties p=new Properties();
				p.load(f);
				String dr=p.getProperty("driver");
				String ur=p.getProperty("url");
				String un=p.getProperty("user");
				String up=p.getProperty("pass");
				Class.forName(dr);
				con=DriverManager.getConnection(ur,un,up);
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}

}
