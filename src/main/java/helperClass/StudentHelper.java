package helperClass;

import model.*;
import service.*;
import java.util.*;

public class StudentHelper {
	public static void startOperationStudent() {
		Scanner sc = new Scanner(System.in);
		// dar veles bnvaychy yekdach bnun thevaycha
		Student s = new Student();
		StudentService sr = new StudentServiceImpl();
		List<Student> list;
		boolean b = true;
		do {
			System.out.println("------------------------------------");
			System.out.println("1 -> Add New Student");
			System.out.println("2 -> View All Student");
			System.out.println("3 -> Update Student Details by Student Id");
			System.out.println("4 -> Delete Event Using event ID");
			System.out.println("5 -> Search Student by Department");
			System.out.println("6 -> Search Student by Email ID");
			System.out.println("7 ->Back To Admin Page");
			System.out.println("------------------------------------");
			System.out.println("Enter Your Choice");
			int ch = sc.nextInt();
			sc.nextLine();
			switch (ch) {
			case 1:
				System.out.println("Enter Student Details");
				System.out.println("Enter Name Of Student");
				String name = sc.nextLine();
				System.out.println("Enter Email of Student");
				String email = sc.nextLine();
				System.out.println("Enter Password (Note use this password to login)");
				String password = sc.nextLine();
				System.out.println("Enter Department like MCS BCS MCA BCA");
				String department = sc.nextLine();
				s.setName(name);
				s.setEmail(email);
				s.setPassword(password);
				s.setDepartment(department);
				b = sr.addStudent(s);
				if (b == true) {
					System.out.println("Student Add Successfully...");

				} else {
					System.out.println("Student Data Not Added .Please Try Again");
				}
				break;
			case 2:
				System.out.println("Student Are Below");
				list = sr.allStudent();
				System.out.println("sid" + "\t" + "name" + "\t" + "email" + "\t" + "password" + "\t" + "department");
				list.forEach(lst -> System.out.println(lst.getSid() + "\t" + lst.getName() + "\t" + lst.getEmail()
						+ "\t" + lst.getPassword() + "\t" + lst.getDepartment()));
				System.out.println("______________________________________");

				break;
			case 3:
				System.out.println("Enter student id to update student");
				int sid = sc.nextInt();
				sc.nextLine(); // jr nahi dil tr error yeto
				System.out.println("Enter new details for " + sid + " user Id");
				System.out.println("Enter name of Student");
				name = sc.nextLine();
				System.out.println("Enter Email of student");
				email = sc.nextLine();
				System.out.println("Enter password of student");
				password = sc.nextLine();
				System.out.println("Enter department of student");
				department = sc.nextLine();
				s.setName(name);
				s.getEmail();
				s.getPassword();
				s.setDepartment(department);
				b = sr.updateStudent(s);
				if (b == true) {
					System.out.println("Update Successfully");
					System.out.println(s.getSid() + "\t" + s.getName() + "\t" + s.getEmail() + "\t" + s.getPassword()
							+ "\t" + s.getDepartment());
				} else {
					System.out.println("Not updated");
				}
				break;
			case 4:
				System.out.println("Enter Student Id to Delete Student");
				sid = sc.nextInt();
				b = sr.deleteStudent(sid);
				if (b == true) {
					System.out.println("Student Data Deleted Sucessfully");
				} else {
					System.out.println("Student Data not deleted");

				}
				break;
			case 5:
				System.out.println("Enter Department Name to Search Students ");
				department = sc.nextLine();
				list = sr.searchByDept(department);
				if(list!=null)
				{
					list.forEach((slist) -> System.out
							.println(slist.getSid() + "\t\t" + slist.getName() + "\t\t" + slist.getEmail() + "\t\t"
									+ slist.getEmail() + "\t\t" + slist.getPassword() + "\t\t" + slist.getDepartment()));
					System.out.println("______________________________________");
				}
				else {
					System.out.println("Data not found");
				}
				break;
			case 6:
				System.out.println("Enter Student Email to Search Students ");
				email = sc.nextLine();
				list = sr.searchByEmail(email);
				if(list!=null)
				{
					list.forEach((slist) -> System.out
							.println(slist.getSid() + "\t\t" + slist.getName() + "\t\t" + slist.getEmail() + "\t\t"
									+ slist.getEmail() + "\t\t" + slist.getPassword() + "\t\t" + slist.getDepartment()));
					System.out.println("______________________________________");
				}
				else {
					System.out.println("Data not found");
				}				break;
			case 7:
				b = false;
			default:
				System.out.println("Enter Your Choice");
			}

		} while (b == true);

	}

}
