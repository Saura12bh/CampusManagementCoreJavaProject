package repository;

import java.util.*;

import databaseConfig.DbConfig;
import model.Event;
import model.Student;

public class EventRegRepoImpl extends DbConfig implements EventRegRepo {

	List<Student> list;

	@Override
	public List<Student> getALlRegStudent(int eid) {
		try {
			list = new ArrayList<>();
			ps = con.prepareStatement(
					"select s.sid,s.name,s.email,s.department from student s join registration r on s.sid=r.sid join event e on r.eid=e.eid where e.eid=?");
			ps.setInt(1, eid);
			rs=ps.executeQuery();
			while(rs.next())
			{
				Student s=new Student();
				s.setSid(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setDepartment(rs.getString(4));
				list.add(s);
			}
		} catch (Exception e) {
			System.out.println(e);

		}
		return list;
	}

	@Override
	public List<Event> getAllRegEvent(int sid) {
		// TODO Auto-generated method stub
		return null;
	}

}
