package helperClass;
import java.util.*;
public class AdminHelper {

	public static  void startOperation()
	{
		Scanner sc=new Scanner(System.in);
		boolean b=true;
	do {
		System.out.println("------------------------------------");
		System.out.println("WelCome Admin ...");
		System.out.println("1 ->Event Operation");
		System.out.println("2 ->Student Operation");
		System.out.println("3 ->Event Registration Operation");
		System.out.println("4 ->Back To Home Page");
		System.out.println("------------------------------------");
		System.out.println("Enter Your choice");
		int ch=sc.nextInt();
		switch(ch)
		{
		case 1:
			System.out.println("Welcome to Event Page");
			EventHelper.startOperationEvent();
			break;
		case 2:
			System.out.println("Welcome to Student Page");
			StudentHelper.startOperationStudent();
			break;
		case 3:
			System.out.println("Welcome to Event Management  Page");
			EventRegHelper.startOperationReg();
		case 4:
			b=false;
			break;
		default:
			System.out.println("Please Enter Valide Choice");
		}

	}while(b==true);
}
}
