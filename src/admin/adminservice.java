package admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import LibraryServices.BookDaoIMPL;
import LibraryServices.MemberDaoIMPL;
import LibraryServices.TransactionDaoIMPL;
import Utility.DataStore;
import model.Book;
import model.Member;

public class adminservice {
	
//  ======================================Book Management===============================================
	public void addbook() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter BookId: ");
		int id=so.nextInt();
		so.nextLine();
		System.out.println("Enter BookTittle: ");
		String tittle=so.nextLine();
		System.out.println("Enter BookAuthor: ");
		String author=so.nextLine();
		System.out.println("Enter BookCopies: ");
		int copies=so.nextInt();
		so.nextLine();
		new BookDaoIMPL().addBook(new Book(id, tittle, author, copies));
	}
	public void removebook() throws SQLException
	{
		Scanner so1=new Scanner(System.in);
		System.out.println("Enter BookId: ");
		int id=so1.nextInt();
		new BookDaoIMPL().removeBook(id);
	}
	public void updatebook() throws SQLException
	{
	   Scanner so=new Scanner(System.in);
	   System.out.println("For Update Book");
	   System.out.println("Enter id.");
	   int id=so.nextInt();
	   new BookDaoIMPL().updateBook(id);
	}
	
	public void returnedbooks() throws SQLException
	{
		new TransactionDaoIMPL().ReturnedBooks();
	}
	public void issuedbooks() throws SQLException
	{
	    new TransactionDaoIMPL().IssuedBooks();
	}
	public void SearchBookById() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book id");
		int id=so.nextInt();
		new BookDaoIMPL().getBookById(id);
	}
	public void SearchBookByTittle() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book Tittle");
		String tittle=so.nextLine();
		new BookDaoIMPL().searchByTitle(tittle);
	}
	public void SearchBookByAuthor()
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book Author");
		String Author=so.nextLine();
	     new BookDaoIMPL().searchByAuthor(Author);
	}
	
//  ====================================Member Management=================================================
	public void addmember() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int id=so.nextInt();
		so.nextLine();
		System.out.println("Enter member name.");
		String name=so.nextLine();
		System.out.println("Enter member mail.");
		String mail=so.next();	
		so.nextLine();
		System.out.println("Enter member phno.");
		String phno=so.nextLine();
		if(mail.contains("@gmail.com")&&phno.length()==10&&phno!=null)
		{
		new MemberDaoIMPL().addMember(new Member(id,name,mail,phno));
		}
		else {
			System.out.println("Invalid Mail or PhoneNo.");
			System.out.print("Again ");
			addmember(); 
		}
	}
	public void removemember() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int id=so.nextInt();
		new MemberDaoIMPL().removeMember(id);
	}
	public void updatemember() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int id=so.nextInt();
		new MemberDaoIMPL().UpdateMember(id);
	}
	public void SearchMemberById() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int id=so.nextInt();
		new MemberDaoIMPL().getMemberById(id);
	}
	public void SearchMemberByName() throws 
SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member name.");
		String name=so.nextLine();
		new MemberDaoIMPL().getMemberByName(name);
	}
	
// =========================================Transaction Management========================================
	
	public void getAllTransaction() throws SQLException
	{
		new TransactionDaoIMPL().getAllTransactions();
	}
	public void getAllViewTransaction() throws SQLException
	{
		new TransactionDaoIMPL().getViewAllTransaction();
	}
	public void updateTransactionById() throws SQLException {
	    Scanner so = new Scanner(System.in);
	    System.out.println("Enter Transaction Id:");
	    int id = so.nextInt();
	    so.nextLine(); // ✅ clear buffer
	    new TransactionDaoIMPL().updateTransaction(id);
	}
	
	public void getTransactionByMember() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int id=so.nextInt();
		new TransactionDaoIMPL().getTransactionsByMember(id);
	}
	public void getTransactionByBook() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter Book id.");
		int id=so.nextInt();
		new TransactionDaoIMPL().getTransactionsByBook(id);
	}
	public void getOverdueBooks() throws SQLException
	{
		System.out.println("OverDue Books: ");
		String getoverduebooks="select bookid,datediff(returndate,issuedate) as Days from transactions;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(getoverduebooks);
		boolean overdue=false;
		while(r.next())
		{
			if(r.getInt(4)>15)
			{
			overdue=true;	
			System.out.println("BookId: "+r.getInt(3)+
					"\nDays: "+r.getInt(4));
			}
		}
	}
	public void calculateFine() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int memberid=so.nextInt();
		so.nextLine();
		System.out.println("Enter Book id.");
		int bookid=so.nextInt();
		String getoverduebooks="select tranid,memberid,bookid,datediff(returndate,issuedate) as Days from transactions where memberid=? and bookid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(getoverduebooks);
		p.setInt(1, memberid);
		p.setInt(2, bookid);
		ResultSet r=p.executeQuery();
		boolean fine=false;
		if(r.next())
		{
			if(r.getInt(4)>15)
			{
			fine=true;	
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nMemberId: "+r.getInt(2)+
					"\nBookId: "+r.getInt(3)+
					"\nDays: "+r.getInt(4));
			int fineperday=5;
			int overduedays=r.getInt(4)-15;
			int fineamount=overduedays*fineperday;
			System.out.println("Have overdue for this member id");
			System.out.println("Fine amount is "+fineamount+".Rs");
			System.out.println("1.PayNow\n2.PayLater");
			int choose=so.nextInt();
			switch(choose)
			{
			case 1:System.out.println("Enter to pay amount.");
			int payamount=so.nextInt();
			fineamount=fineamount-payamount;
			String updatefine="update transactions set fine="+fineamount+" where memberid=? and bookid=?";
			PreparedStatement p1=c.prepareStatement(updatefine);
			p1.setInt(1, memberid);
			p1.setInt(2, bookid);
			int r1=p1.executeUpdate();
			if(r1>0)
				System.out.println("Clear the fine amount.");
			else System.out.println("Not clear the fine amount.");
			break;
			case 2:{System.out.println("This member id bending fine amount is "+fineamount);
			String updatefine1="update transactions set fine="+fineamount+" where memberid=? and bookid=?";
			PreparedStatement p2=c.prepareStatement(updatefine1);
			p2.setInt(1, memberid);
			p2.setInt(2, bookid);
			int r2=p2.executeUpdate();
			if(r2>0)
				System.out.println("fine added.");
			else System.out.println("fine not added.");
			return;}
			default :System.out.println("Invalid Option.");
			calculateFine();
			}
			}
		}
		else {
			System.out.println("No Transaction between this memberid and bookid");
		}
		if(fine==false)
			System.out.println("Have No fine for this member id.");
		c.close();
	}
	public void clearFine() throws SQLException
	{
		Scanner so=new Scanner(System.in);
		System.out.println("Enter member id.");
		int memberid=so.nextInt();
		so.nextLine();
		System.out.println("Enter book id.");
		int bookid=so.nextInt();
		String checkfine="select memberid,bookid,fine from transactions where memberid=? and bookid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(checkfine);
		p.setInt(1, memberid);
		p.setInt(2, bookid);
	    ResultSet r=p.executeQuery();
	    if(r.next())
	    {
	    	System.out.println("MemberId: "+r.getInt(1)+
					"\nBookId: "+r.getInt(2)+
					"\nFine: "+r.getInt(3));
	    	int fineamount=r.getInt(3);
	    	System.out.println("Your Fine Amount is "+fineamount);
	    	if(fineamount>0)
	    	{
	    	System.out.println("Pay Amount.");
	    	int payamount=so.nextInt();
	    	fineamount-=payamount;
	    	String clearfine="update transactions set fine=? where memberid=? and bookid=?;";
			PreparedStatement p1=c.prepareStatement(clearfine);
			p1.setInt(1, fineamount);
			p1.setInt(2, memberid);
			p1.setInt(3, bookid);
		    int r1=p1.executeUpdate();
		    if(r1>0)
		    	System.out.println("Clear the fine amount.");
		    else System.out.println("Not clear the fine amount.");
	    	}
	    	else System.out.println("Have no fine amount for this member id.");	
	    }
	    else {
	    	System.out.println("Not found this memberid and bookid Transaction.");
	    }
		
	}
//	 ==========================================Reports====================================================
	public void getTotalBookCounts() throws SQLException
	{
		String librarybooks="select sum(copies) from books;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(librarybooks);
		r.next();
		String tranbooks="select count(bookid) from transactions;";
		Statement s1=c.createStatement();
		ResultSet r1=s1.executeQuery(tranbooks);
		r1.next();
		System.out.println(r.getInt(1)+r1.getInt(1)+" Books Have in this Library.\n");
	}
	public void getTotalMemberCounts() throws SQLException
	{
		String totalbooks="select count(membername) from members;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(totalbooks);
		r.next();
		if(r.getInt(1)>0)
		System.out.println(r.getInt(1)+" Members Active in this Library.\n");
		else System.out.println("Have no active members in this Library.\n");
	}
	public void getTotalAvailableBooks() throws SQLException
	{
		String totalbooks="select sum(copies) from books;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(totalbooks);
		r.next();
		if(r.getInt(1)>0)
		System.out.println(r.getInt(1)+" Books Have in this Library.\n");
		else System.out.println("Have no books in this Library.\n");
	}
	public void getTotalIssuedBooks() throws SQLException
	{
		String totalissuedbooks="select count(bookstatus) from transactions where bookstatus like '%issued%';";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(totalissuedbooks);
		r.next();
		if(r.getInt(1)>0)
		System.out.println(r.getInt(1)+" Total issued books from this Library.\n");
		else System.out.println("Have no issued books in this Library.\n");
	}
	public void gettotalReturnedBooks() throws SQLException {
		// TODO Auto-generated method stub
		String totalreturnedbooks="select count(bookstatus) from transactions where bookstatus like '%return%';";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(totalreturnedbooks);
		r.next();
		if(r.getInt(1)>0)
		System.out.println(r.getInt(1)+" Total returned books from this Library.\n");
		else System.out.println("Have no returned books in this Library.\n");
		
	}
	public void gettotalTransactionCounts() throws SQLException {
		// TODO Auto-generated method stub
		String totalreturnedbooks="select count(tranid) from transactions;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(totalreturnedbooks);
		r.next();
		if(r.getInt(1)>0)
		System.out.println(r.getInt(1)+" Total transactions from this Library.\n");
		else System.out.println("Have no transactions in this Library.\n");
	}

}
