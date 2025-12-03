package service;

import model.Student;
import repository.*;

public class ValidateStudentServiceImpl implements ValidateStudentService{

	ValidateStudentRepo vsr=new ValidateStudentRepoImpl();
	@Override
	public boolean loginStudent(Student s) {
		// TODO Auto-generated method stub
		return vsr.loginStudent(s);
	}
	public int getStudentId(String email,String password)
	{
		return vsr.getStudentId(email,password);
	}
}
