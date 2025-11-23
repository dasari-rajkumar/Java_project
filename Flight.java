import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
class Flight
{
	private int flightID;
	private String source;
	private String destination;
	private double price;
	public int getflightID()
	{
		return flightID;
	}
	public void setflightID(int flightID)
	{
		this.flightID = flightID;
	}
	public String getsource()
	{
		return source;
	}
	public void setsource(String source)
	{
		this.source = source;
	}
	public String getdestination()
	{
		return destination;
	}
	public void setdestination(String destination)
	{
		this.destination = destination;
	}
	public double price getprice()
	{
		return price;
	}
	public void calculateprice()
	{
		if(source.equals("Hyderabad")&&destination.equals("Dubai"))
		{
			price = 500000;
		}
		else
		{
			price = 600000;
		}
	}
}
public class flightbookingapp
{
	public static void main(String[] args)
	{
		try{
			Class.forName("cm.mysql.c.jdbc.Driver");
			Connection con =  DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","Password@123");
			PreparedStatement pst = con.prepareStatement("inster into flight values(?,?,?,?)");
		Flight obj = new Flight();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter FlightID: ");
		obj.setflightID(sc.nextInt());
		System.out.println("Enter Source: ");
		obj.source(sc.next());
		System.out.println("Enter Desination: ");
		obj.destination(sc.next());
		obj.calculateprice();
		
		pst.setInt(1,obj.getflightID());
		pst.setString(2,obj.getsource());
		pst.setString(3,obj.getdestination());
		pst.setDouble(4,obj.getprice());
		
		pst.executeUpdate();
		System.out.println("Flight Bokked Successfullt");
		SYstem.out.println("Calculated price for destination is: " + obj.getprice());
		pst.close();
		con.close();
		}
		catch(Exception e){
		e.printStackTrace();
		}

	}
}