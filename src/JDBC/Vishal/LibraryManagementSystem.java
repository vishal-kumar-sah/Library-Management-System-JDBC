package JDBC.Vishal;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class LibraryManagementSystem {
	String driver="oracle.jdbc.OracleDriver";
	String dburl="jdbc:oracle:thin:@localhost:1521:orcl";
	String uname="vishal";
	String upwd="12345";
	String sqlQuery1="select * from library";
	Scanner sc=new Scanner(System.in);
	

	
		
	void library() {
		
		  System.out.println("connecting ");
		
		try {
			
			Class.forName(driver);
			  Connection con = DriverManager.getConnection(dburl,uname,upwd);
			  System.out.println("connetion created");
			  con.close();
			  
			while(true) {
				System.out.println("=====================================");
				System.out.println("======Choose Option====== ");
				System.out.println("1 Add book to the library");
				System.out.println("2 Retrieve specific book");
				System.out.println("3 Delete  specific book");
				System.out.println("4 View all the book");
				System.out.println("5 Exit");
				System.out.println("======================================");
				int choice =Integer.parseInt(sc.nextLine());
				switch(choice) {
					case 1:
						System.out.println("1 Add book to the library");
						addBook();
						break;
					case 2:
						System.out.println("2 Retrieve specific book");
						 RetrieveBook();
						break;
					case 3:
						System.out.println("3 Delete  specific book");
						deleteBook();
						break;
					case 4:
						System.out.println("4 View all the book");
						viewBookdata();
						break;
					case 5:
						System.out.println("5 Exit");
						System.out.println("Thank you ");
						System.exit(0);
						break;
					default : System.out.println("Choose a valid option");
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	
	void addBook() {
		System.out.println("adding book");
		
		System.out.println("Enter book id");
		int bid=Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter book name");
		String  bname=sc.nextLine();
		
		System.out.println("Enter book author ");
		String  bauthor =sc.nextLine();
		
		System.out.println("Enter book genere ");
		String  bgenere =sc.nextLine();
		
		System.out.println("Enter book cost ");
		int  bcost =Integer.parseInt(sc.nextLine());
		
		
		try {
			  Class.forName(driver);
			  Connection con = DriverManager.getConnection(dburl,uname,upwd);
			  Statement stm=con.createStatement();
			  int rowCount=stm.executeUpdate( "INSERT INTO LIBRARY VALUES("+bid+",'"+bname+"','"+bauthor+"','"+bgenere+"',"+bcost+")" );
			  if(rowCount==0) {
				  System.out.println("not adding");
			  }else {
				  System.out.println(rowCount+"book adding ");
			  }
			
			  stm.close();
			  con.close();

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	void RetrieveBook(){
		System.out.println("Retrieving Book");
		
		System.out.println("which book you want to check ");
		int bid=Integer.parseInt(sc.nextLine());
		
		try {
			Class.forName(driver);
			Connection con=DriverManager.getConnection(dburl, uname, upwd);
			Statement stm=con.createStatement();
			ResultSet rs=stm.executeQuery(" select * from library where bookid = "+bid);
			
			boolean found=false;
			while(rs.next()) {
				found =true;
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
				
			}
			
			if(!found) {
				System.out.println("Book id " + bid + " does not exist in library");
			}
			rs.close();
			stm.close();
			con.close();

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	void deleteBook(){
		System.out.println("deleting book ");
		
		System.out.println("which id you want to delete data");
		int bid=Integer.parseInt(sc.nextLine());
		
		try {
			Class.forName(driver);
			Connection con=DriverManager.getConnection(dburl, uname, upwd);
			Statement stm=con.createStatement();
			int rowCount=stm.executeUpdate(" delete  from library where bookid = "+bid);
			
			

			if(rowCount == 0) {
				System.out.println("Book id " + bid + " does not exist in library");
			} else {
				System.out.println("Book deleted successfully");
			}
			
			stm.close();
			con.close();

		}catch(Exception e) {
			e.printStackTrace();
			
		}
	}
	
	void viewBookdata(){
		System.out.println("viewing book store");
		
		try {
			Class.forName(driver);
			Connection con=DriverManager.getConnection(dburl, uname, upwd);
			Statement stm=con.createStatement();
			ResultSet rs=stm.executeQuery(sqlQuery1);
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getInt(5));
			}
			
			rs.close();
			stm.close();
			con.close();

		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		LibraryManagementSystem lms= new LibraryManagementSystem();
		lms.library();
	}

}
