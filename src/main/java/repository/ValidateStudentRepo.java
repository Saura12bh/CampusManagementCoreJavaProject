package repository;
import model.*;
public interface ValidateStudentRepo {
	public boolean loginStudent(Student s);
	public int getStudentId(String name,String password);

}
