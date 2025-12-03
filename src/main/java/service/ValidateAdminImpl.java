package service;

import model.AdminLogin;
import repository.*;
public class ValidateAdminImpl implements ValidateAdmin {

	ValidateAdminRepo var=new ValidateAdminRepoImpl();
	@Override
	public boolean verifyAdminLogin(AdminLogin al) {
		
		return var.validateAdminLogin(al);
	}

}
