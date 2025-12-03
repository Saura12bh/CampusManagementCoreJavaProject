package service;

import model.EventRegisterModel;
import repository.*;

public class StudentEventRegServiceImpl implements StudentEventRegService{
	StudentEventRegRepo ser=new StudentEventRegRepoImpl();
	@Override
	public boolean registerStudentForEvent(EventRegisterModel model) {
		// TODO Auto-generated method stub
		return ser.registerStudentForEvent(model);
	}

}
