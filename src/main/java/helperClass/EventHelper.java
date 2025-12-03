package helperClass;

import service.*;
import java.util.*;
import model.*;

public class EventHelper {

	public static void startOperationEvent() {
		Scanner sc = new Scanner(System.in);
		List<Event> list;
		EventService er = new EventServiceImpl();

		boolean b = true;
		do {
			System.out.println("------------------------------------");
			System.out.println("1 -> Add New Event");
			System.out.println("2 -> View All Events");
			System.out.println("3 -> View Upcoming Events");
			System.out.println("4 -> Delete Event Using event ID");
			System.out.println("5 -> Update Event Details by Event Name");
			System.out.println("6 ->Back To Admin Page");
			System.out.println("------------------------------------");
			System.out.println("Enter Your Choice");
			int ch = sc.nextInt();
			sc.nextLine();
			switch (ch) {
			case 1:
				System.out.println("Enter Event Details");
				System.out.println("Enter Event Name : ");
				String name = sc.nextLine();

				System.out.println("Enter Date of the event i.e. on which date event is paln (yyyy-mm-dd) : ");
				String inputDate = sc.nextLine();
				// need to convert sting into java.sql.Date
				// if we not convert this sting into date then value is not inserted in
				// DB and we get exception : java.sql.SQLException: Data truncated for column
				// 'edate'
				java.sql.Date eventDate = java.sql.Date.valueOf(inputDate);

				System.out.println("Enter Event Venue i.e Location of the Event  : ");
				String venue = sc.nextLine();
				System.out.println("Enter Student Capacity for the  given Event : ");
				int capacity = sc.nextInt();
				Event e = new Event();
				e.setName(name);
				e.setEdate(eventDate);
				e.setVenue(venue);
				e.setCapacity(capacity);
				b = er.isAddEvent(e);
				if (b == true) {
					System.out.println("Event Add Successfully");
				} else {
					System.out.println("Event Not add .Please Try Again...");
				}
				break;
			case 2:
				list = er.getAllEvents();
				System.out.println("Events Are Below");
				System.out.println("eid" + "\t\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");
				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t\t" + lst.getEdate()
						+ "\t\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				break;
			case 3:
				list = er.getUpComingEvents();
				System.out.println("Upcoming Events are Below from Today");
				System.out.println("eid" + "\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");

				list.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t" + lst.getEdate()
						+ "\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
				System.out.println("______________________________________");
				break;
			case 4:
				System.out.println("Enter Event Id to Delete event");
				int eid = sc.nextInt();
				b = er.isDeleteEvent(eid);
				if (b == true) {
					System.out.println("Event Delete SuccessFully from the List...........");
				} else {
					System.out.println("Event Not Deleted some Error is Occure");
				}
				System.out.println("______________________________________");
				break;
			case 5:
				System.out.println("Enter Event Name to update Event Details : ");
				name = sc.nextLine();
				System.out.println("Enter New Event Details which we want to change : ");

				System.out.println("Enter Event Name : ");
				String ename = sc.nextLine();
				System.out.println("Enter Event Date (YY-MM-DD): ");
				inputDate = sc.nextLine();

				eventDate = java.sql.Date.valueOf(inputDate);

				System.out.println("Enter Event Venue : ");
				venue = sc.nextLine();
				System.out.println("Enter Student Capacity for the  given Event : ");
				capacity = sc.nextInt();

				Event e1 = new Event();
				e1.setName(ename);
				e1.setEdate(eventDate);
				e1.setVenue(venue);
				e1.setCapacity(capacity);

				b= er.isUpdateEvent(e1);
				if (b==true) {
					System.out.println("Event Details Updated SuccessFully............");
					System.out.println(
							e1.getEid() + "\t\t" + e1.getName() + "\t\t" + e1.getEdate()
									+ "\t\t" + e1.getVenue() + "\t\t" + e1.getCapacity());
				} else {
					System.out.println("Event Details NOT Updated Something Wrong ....");
				}
				break;
			case 6:
				b = false;
			default:
				System.out.println("Enter Your Choice");
			}

		} while (b == true);
	}
}
