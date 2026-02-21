package jdbccrudeoperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class crudoperations {
	private static final String Driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/crud";
	private static final String username="root";
	private static final String password="rajee@3993";
	
	public static void main(String[] args) {
		Scanner src=new Scanner(System.in);
		int ch;
		do {
		partydetails();
		ch=Integer.parseInt(src.next());
		
		switch (ch) {
		case 1:
			insertdata();
			
			break;
		case 2:
			updatedata();
			
			break;
		case 3:
			deletedata();
			
			break;
		case 4:
			getall();
			
			break;
		case 5:
			getby();
			
			break;
		case 6:
			login();
			
			break;
		case 7:
			System.exit(0);
			break;
		default:
			System.out.println("invalid option");
		}
		}while(ch>0);
	}

	private static void login() {
		// TODO Auto-generated method stub
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(Driver);
			Connection conn=DriverManager.getConnection(url,username,password);
			String sql="select * from register where email=? and password=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("enter  mail");
			pmst.setString(1, src.next());
			System.out.println("enter  password");
			pmst.setString(2, src.next());
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				System.out.println("id:"+rs.getInt("id"));
				System.out.println("pin:"+rs.getString("pin"));
				System.out.println("email:"+rs.getString("email"));
				System.out.println("password"+rs.getString("password"));
			}
		
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
 
		
	}

	private static void getby() {
		// TODO Auto-generated method stub
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(Driver);
			Connection conn=DriverManager.getConnection(url,username,password);
			String sql="select * from register where pin=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("enter  pin");
			pmst.setString(1, src.next());
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				System.out.println("id:"+rs.getInt("id"));
				System.out.println("pin:"+rs.getString("pin"));
				System.out.println("email:"+rs.getString("email"));
				System.out.println("password"+rs.getString("password"));
			}
		
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}

		
	}

	private static void getall() {
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(Driver);
			Connection conn=DriverManager.getConnection(url,username,password);
			String sql="select * from register";
			PreparedStatement pmst=conn.prepareStatement(sql);
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				System.out.println("id:"+rs.getInt("id"));
				System.out.println("pin:"+rs.getString("pin"));
				System.out.println("email:"+rs.getString("email"));
				System.out.println("password"+rs.getString("password"));
			}
		
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}


	}

	private static void deletedata() {
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(Driver);
			Connection conn=DriverManager.getConnection(url,username,password);
			String sql="delete from register where pin=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("enter  pin");
			pmst.setString(1, src.next());
			int i=pmst.executeUpdate();
			if(i==0) {
				System.out.println("data deleted");
			}
			else {
				System.out.println("data not deleted");
			}
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}

	

	
	}

	private static void updatedata () {
		
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(Driver);
			Connection conn=DriverManager.getConnection(url,username,password);
			String sql="update register set pin=?,email=?,password=?,name=? where pin=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("enter new pin");
			pmst.setString(1, src.next());
			System.out.println("enter new email");
			pmst.setString(2, src.next());
			System.out.println("enter new password");
			pmst.setString(3, src.next());
			System.out.println(" enter new name");
			pmst.setString(4, src.next());
			System.out.println("enter old pin");
			pmst.setString(5, src.next());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("data updateSd");
			}
			else {
				System.out.println("data not inserted");
			}
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}

	}

	private static void insertdata() {
		
		try {
			Scanner src=new Scanner(System.in);
			Class.forName(Driver);
			Connection conn=DriverManager.getConnection(url,username,password);
			String sql="insert into register(pin,email,password,name)values(?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			System.out.println("enter pin");
			pmst.setString(1, src.next());
			System.out.println("enter email");
			pmst.setString(2, src.next());
			System.out.println("enter password");
			pmst.setString(3, src.next());
			System.out.println("enter name");
			pmst.setString(4, src.next());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("data inserted");
			}
			else {
				System.out.println("data not inserted");
			}
			pmst.close();
			conn.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}

	private static void partydetails() {
		// TODO Auto-generated method stub
		System.out.println("choose the option");
		System.out.println("\t1.insert data");
		System.out.println("\t2.update data");
		System.out.println("\t3.delete data");
		System.out.println("\t4.getall");
		System.out.println("\t5.getby");
		System.out.println("\t6.login");
		System.out.println("\t7.EXIT");
	}

	

}
