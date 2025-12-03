package model;

import java.util.*;
import lombok.Data;

@Data
public class Event {
	private int eid;
	private String name;
	private Date edate;
	private String venue;
	private int capacity;
	private int registered;
	private int available;

}
