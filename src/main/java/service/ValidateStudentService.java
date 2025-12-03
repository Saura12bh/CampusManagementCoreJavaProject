package service;
import model.*;
public interface ValidateStudentService {
	public boolean loginStudent(Student s);
	public int getStudentId(String name,String password);

}
