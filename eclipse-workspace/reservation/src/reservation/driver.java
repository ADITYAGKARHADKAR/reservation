package reservation;

import java.util.*;

public class driver {
	public String from_city;
	public String from_country;
	public String to_city;
	public String to_country;
	void getinput()
	{
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter the respective cities and countries:\n");
        from_city=sc.nextLine();
        from_country=sc.nextLine();
        to_city=sc.nextLine();
        to_country=sc.nextLine();
        sc.close();
		
	}
    public static void main(String[] args) {
    	driver d=new driver();
    	d.getinput();        
        Route r = new Route(d.from_city,d.from_country,d.to_city,d.to_country);

        boolean result = r.checkrootcsv("C:\\Users\\LENOVO\\eclipse-workspace\\reservation\\bin\\reservation\\cities.csv");

        System.out.println(result);
        
        String url = "jdbc:mysql://localhost:3306/reservation";
        String user = "root";
        String password = "aditya";

        boolean dbResult = r.checkrootdbms(url, user, password);

        System.out.println("DB Result: " + dbResult);

      
    }
}