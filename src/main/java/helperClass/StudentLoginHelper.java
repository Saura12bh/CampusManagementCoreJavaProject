package helperClass;
import java.util.*;

import clientApp.CampusManagementMainClass;
import model.*;
import service.EventService;
import service.EventServiceImpl;
import service.*;
import service.ValidateStudentServiceImpl;
public class StudentLoginHelper {

	public static void startOperationStudent()
	{
		List<Event> list;
		EventService er = new EventServiceImpl();
		Student s=new Student();
		Scanner sc=new Scanner(System.in);
		boolean home=true;
		do {
			System.out.println("----------------------------------");
			System.out.println("Student Operations");
			System.out.println("1 -> List of all Events");
			System.out.println("2 ->List of all Upcoming Events");
			System.out.println("3 ->Register for the Events");
			System.out.println("4  ->View Registered Events");
			System.out.println("5 ->Back to Home Page");
			System.out.println("----------------------------------");
			System.out.println("Enter Your Choice");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:
				list = er.getAllEvents();
				System.out.println("Events Are Below");
				System.out.println("eid" + "\t\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");
				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t\t" + lst.getEdate()
						+ "\t\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				break;
			case 2:
				list = er.getUpComingEvents();
				System.out.println("Upcoming Events are Below from Today");
				System.out.println("eid" + "\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");

				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t" + lst.getEdate()
						+ "\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				break;
			case 3:
//				System.out.println("Enter Event Id to register for Event");
//				int eid=sc.nextInt();
//				//to getting student id
//				System.out.println("student Id =>"+CampusManagementMainClass.id);
//				System.out.println("Enter Student id which we want to register to the event :");
//				int sid=sc.nextInt();
				System.out.println("Enter Event Id which we want to allow to register to Student :");
				int eid=sc.nextInt();
				
				EventRegisterModel model = new EventRegisterModel();
				model.setSid(CampusManagementMainClass.id);
				model.setEid(eid);
				//model.setRegdate(regDate);
				
				StudentEventRegService ser=new StudentEventRegServiceImpl();
				boolean b = ser.registerStudentForEvent(model);
				if(b) {
					System.out.println("Student Registration for the Event Succesfull... ");
				}
				else {
					System.out.println("Student NOT Register Some thing Wrong... ");
				}
				
				break;
			case 5:
				home=false;
				break;
				default:
					System.out.println("Please Enter Valid Choice");

			}
		}while(home==true);
	}
}
