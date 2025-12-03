package repository;
import databaseConfig.DbConfig;
import model.Student;
public class ValidateStudentRepoImpl extends DbConfig implements ValidateStudentRepo {

	@Override
	public boolean loginStudent(Student s) {
		try {
			ps=con.prepareStatement("select * from student where email=? and password=?");
			ps.setString(1,s.getEmail());
			ps.setString(2,s.getPassword());
			rs=ps.executeQuery();
			if(rs.next())
			{
				return true;
			}
			else {
				return false;
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
			return false;
		}

	}
	
	public int getStudentId(String name,String password)
	{
		try {
			ps=con.prepareStatement("select * from student where email=? and password=?");
			ps.setString(1,name);
			ps.setString(2,password);
			rs=ps.executeQuery();
			if(rs.next())
			{
				return rs.getInt(1); 
			}
			else {
				return 0;
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
			return 0;
		}

	}

}
