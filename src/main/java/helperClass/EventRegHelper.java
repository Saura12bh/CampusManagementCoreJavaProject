package helperClass;

import java.util.*;
import model.*;
import service.*;

public class EventRegHelper {
	public static void startOperationReg() {
		List<Event> list;
		List<Student> list1;
		EventRegService ers = new EventRegServiceImpl();
		StudentService sr = new StudentServiceImpl();
		EventService er = new EventServiceImpl();
		Event model=new Event();
		Scanner sc = new Scanner(System.in);
		boolean b = true;
		do {
			System.out.println("------------------------------------");
			System.out.println("1 -> View Registrations Event-wise");
			System.out.println("2 -> View Registrations Student-wise:");
			System.out.println("3 -> Check Event Capacity:");
			System.out.println("7 ->Back To Admin Page");
			System.out.println("------------------------------------");
			System.out.println("Enter Your Choice");
			int ch = sc.nextInt();
			sc.nextLine();
			switch (ch) {
			case 1:
				// All students of a specific event
				list = er.getAllEvents();
				System.out.println("Events Are Below");
				System.out.println("eid" + "\t\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");
				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t\t" + lst.getEdate()
						+ "\t\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				System.out.println("Enter Event Id for Checking Registration ");
				int eid = sc.nextInt();
				list1 = ers.getALlRegStudent(eid);
				if (list != null) {
					System.out.println("All Student Who Register for the " + eid + "Event");
					System.out.println("sid" + "\t" + "name" + "\t" + "email" + "\t" + "department");
					list1.forEach(lst -> System.out.println(
							lst.getSid() + "\t" + lst.getName() + "\t" + lst.getEmail() + "\t" + lst.getDepartment()));
					System.out.println("______________________________________");
				}
				else {
					System.out.println("Student Not found");
				}
				break;
			case 2:
				// All events attended by a specific student
				System.out.println("Student Are Below");
				list1 = sr.allStudent();
				System.out.println("sid" + "\t" + "name" + "\t" + "email" + "\t" + "department");
				list1.forEach(lst -> System.out.println(
						lst.getSid() + "\t" + lst.getName() + "\t" + lst.getEmail() + "\t" + lst.getDepartment()));
				System.out.println("______________________________________");
				System.out.println("Enter Student Id to Check which Event are Registered By Student");
				int sid = sc.nextInt();
				list = ers.getAllRegEvent(sid);
				System.out.println("Events Are Below");
				System.out.println("eid" + "\t\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");
				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t\t" + lst.getEdate()
						+ "\t\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				break;
			case 3:
				list = er.getAllEvents();
				System.out.println("Events Are Below");
				System.out.println("eid" + "\t\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");
				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t\t" + lst.getEdate()
						+ "\t\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				System.out.println("Enter Event Id to Display Capacity");
				eid=sc.nextInt();
				model=ers.getEventCapacityDetails(eid);
				if(model!=null)
				{
					System.out.println("\n------ Event Capacity Status ------");
				    System.out.println("Event ID        : " + model.getEid());
				    System.out.println("Event Name      : " + model.getName());
				    System.out.println("Capacity        : " + model.getCapacity());
				    System.out.println("Registered      : " + model.getRegistered());
				    System.out.println("Available Seats : " + model.getAvailable());
				    System.out.println("-----------------------------------");
				}
				else {
					System.out.println("Event Not Found");

				}
				break;
			case 7:
				b = false;
			default:
				System.out.println("Enter Your Choice");
			}

		} while (b == true);

	}

}
