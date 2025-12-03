package clientApp;
import java.util.Scanner;
import model.*;
import helperClass.*;
import service.*;
import repository.*;
public class CampusManagementMainClass {

	public static int id;
	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
		do {
			System.out.println("------------------------------------");
			System.out.println("Welcome to Campus Management System");
			System.out.println("1 -> Admin Login");
			System.out.println("2 -> Student Login");
			System.out.println("3  ->Exit");
			System.out.println("------------------------------------");
			System.out.println("Enter Your Choice ");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
				System.out.println("Welcome to Admin Page.....");
				System.out.println("Enter UserName");
				String username=sc.nextLine();
				System.out.println("Enter Password");
				String password=sc.nextLine();
				AdminLogin al=new AdminLogin();
				al.setUsername(username);
				al.setPassword(password);
				ValidateAdmin  va=new ValidateAdminImpl();
				boolean b=va.verifyAdminLogin(al);
				if(b==true)
				{
					System.out.println("Admin Login successfully");
					AdminHelper.startOperation();
				}
				else {
					System.out.println("please enter validate Information");
				}
				break;
			case 2:
				System.out.println("Welcome to Student Page...");
				System.out.println("Enter Student Email");
				String email=sc.nextLine();
				System.out.println("Enter Password");
				password=sc.nextLine();
				Student s=new Student();
				s.setEmail(email);
				s.setPassword(password);
				ValidateStudentService vss=new ValidateStudentServiceImpl();
				b=vss.loginStudent(s);

				//id bhetnya sathi
				 id=vss.getStudentId(email, password);
				System.out.println(id);

				if(b==true)
				{
				System.out.println("Student Login SuccessFully ");
				StudentLoginHelper.startOperationStudent();
				}
				else {
					System.out.println("Enter Validate Email and Password");
				}
				break;
			case 3:
				System.out.println("Thank You ...");
				System.exit(0);
				
				default:
				System.out.println("Wrong choice");
			}
			
		}while(true);

	}

}
