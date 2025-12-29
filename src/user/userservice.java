package user;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import LibraryServices.BookDaoIMPL;
import LibraryServices.TransactionDaoIMPL;
import LibraryServices.MemberDaoIMPL;
import Utility.DataStore;

public class userservice {
	public void searchbookbyid() throws  SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book id.");
		int id=so.nextInt();
		new BookDaoIMPL().getBookById(id);
	}
	public void searchbookbytittle() 
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book Tittle.");
		String Tittle=so.nextLine();
		new BookDaoIMPL().searchByTitle(Tittle);
	}
	public void searchbookbyauthor() 
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book Author.");
		String Author=so.nextLine();
		new BookDaoIMPL().searchByAuthor(Author);
	}
	public void borrowbook() throws SQLException 
	{
		int borrowlimit=5;
	    Scanner so = new Scanner(System.in);
	    System.out.println("Enter Your Id.");
	    int memberid = so.nextInt();
	    so.nextLine(); 
	    Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
	    ResultSet r1=s.executeQuery("select * from members where memberid="+memberid+";");
	    if(r1.next())
	    {
	    	System.out.println("Enter book id.");
		    int bookid=so.nextInt();
		    ResultSet r=s.executeQuery("select copies from books where bookid="+bookid+";");
	    if(r.next()&&r.getInt(1)>0)
	    {
	    	int bookcopies=r.getInt(1);
	    	ResultSet r2=s.executeQuery("select count(bookstatus) from transactions where memberid="
	    	                             +memberid+" and bookstatus like '%issue%';");
	    	if(r2.next())
	    	{
	    		if(r2.getInt(1)<=borrowlimit)
	    		{
	    		System.out.println("Enter Today date yyyy-MM-dd.");
	    		String date=so.next();
	    		java.sql.Date issuedate=java.sql.Date.valueOf(date);
	    		PreparedStatement p=c.prepareStatement("update books set copies=? where bookid=?;");
	    		p.setInt(1, bookcopies-1);
	    		p.setInt(2, bookid);
	    		int n=p.executeUpdate();
	    		if(n>0)
	    		{
	    		System.out.println("✅ Book borrowed successfully.\r\n"
	    					+ "Book ID: "+bookid+"\r\n"
	    					+ "Please return within 15 days.");
	    	    new TransactionDaoIMPL().addTransaction(memberid,bookid,issuedate,null,"Issued",1);
	    	    }
	    		else System.out.println("❌ Book borrowing failed. Please try again.");
	    		}
	    		else System.out.println(""
	    				+ "❌ Borrow limit reached.\r\n"
	    				+ "You have already borrowed the maximum allowed books 5.\r\n"
	    				+ "Please return a book to borrow a new one.");
	    	}	
	    	else {
	    		System.out.println(""
	    				+ "❌ Borrow limit reached.\r\n"
	    				+ "You have already borrowed the maximum allowed books 5.\r\n"
	    				+ "Please return a book to borrow a new one.");
	    	}
	    }
	    else {
	    	System.out.println("Book copies is not available.");
	    }
	    }
	    else {System.out.println("Member id not found.");
	    	System.out.println("No you are not member in this library.");}    
	}
	public void returnbook() throws SQLException 
	{
	    Scanner so = new Scanner(System.in);
	    System.out.println("Enter Your Id.");
	    int memberid = so.nextInt();
	    so.nextLine(); 
	    Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
	    ResultSet r1=s.executeQuery("select * from members where memberid="+memberid+";");
	    if(r1.next())
	    {
	    	System.out.println("Enter book id.");
		    int bookid=so.nextInt();
		    ResultSet r=s.executeQuery("select copies from books where bookid="+bookid+";");
	    if(r.next())
	    {
	    	int bookcopies=r.getInt(1);
	    	ResultSet r2=s.executeQuery("select *from transactions where bookid="+bookid+" and memberid="+memberid+" and bookstatus='Issued';");
	    	if(r2.next())
	    	{
	    		System.out.println("Enter Today date yyyy-MM-dd.");
	    		String date=so.next();
	    		java.sql.Date returndate=java.sql.Date.valueOf(date);
	    		PreparedStatement p1=c.prepareStatement("update transactions set bookstatus=?,returndate=? where memberid=? and bookid=?;");
	    		p1.setString(1, "Returned");
	    		p1.setDate(2, returndate);
	    		p1.setInt(3, memberid);
	    		p1.setInt(4, bookid);
	    		int n=p1.executeUpdate();
	    		PreparedStatement p=c.prepareStatement("update books set copies=? where bookid=?;");
	    		p.setInt(1, bookcopies+1);
	    		p.setInt(2, bookid);
	    		int n1=p.executeUpdate();
	    		if(n1>0)
	    		{
	    		System.out.println("✅ Book Returned successfully.\r\n"
	    					+ "Book ID: "+bookid+"\r\n");
	    		if(n>0)
	    		System.out.println("Transaction updated successfully.\n");
	    		else System.out.println("Transaction not updated.\nPlease call the admin to update your transaction.\n");
	    	    }
	    		else System.out.println("❌ Book Return failed. Please try again.\n");
	    	}	
	    	else {
	    		System.out.println("This book is not issued to you\n");
	    	}
	    }
	    else {
	    	System.out.println("Invalid book ID.");
	    }
	    }
	    else System.out.println("Invalid member ID. You are not registered");
	}
	public void borrowedbooks() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter your id.");
		int memberid=so.nextInt();
		so.nextLine();
		String borrowedbooks="select tranid,memberid,bookid from transactions where memberid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(borrowedbooks);
		p.setInt(1, memberid);
	    ResultSet r=p.executeQuery();
	    int borrowbookscount=0;
	    while(r.next())
	    {
	    	System.out.println("TransactionsId: "+r.getInt(1)+
	    			"\nMemberId: "+r.getInt(2)+
	    			"\nBookId: "+r.getInt(3)+"\n");
	    	borrowbookscount++;
	    }
	    System.out.println("You total borrowed boooks are "+borrowbookscount+"\n");
	    c.close();
	}
	public void checkingmyfines() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter your id.");
		int memberid=so.nextInt();
		so.nextLine();
		String checkfine="select memberid,bookid,fine from transactions where memberid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(checkfine);
		p.setInt(1, memberid);
	    ResultSet r=p.executeQuery();
	    int totalfine=0;
	    while(r.next())
	    {
	    	System.out.println("MemberId: "+r.getInt(1)+
					"\nBookId: "+r.getInt(2)+
					"\nFine: "+r.getInt(3)+"\n");
	    	totalfine+=r.getInt(3);
	    }
	    System.out.println("Your total fine amount is "+totalfine+" Rs.\n");
	    c.close();
	}
	public void viewMyTransaction()throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Your Id Number.");
		int id=so.nextInt();
		new MemberDaoIMPL().viewmyTransaction(id);
		}
	

}
