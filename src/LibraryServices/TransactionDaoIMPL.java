package LibraryServices;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import Utility.DataStore;
import model.Transaction;

public class TransactionDaoIMPL implements TransactionDao{
//	String dateStr = "2025-10-06";
//	java.sql.Date sqlDate = java.sql.Date.valueOf(dateStr);

	@Override
	public void addTransaction(int memberid,int bookid,Date issuedate,Date returndate,String bookstatus,int opeartion) throws SQLException {
		// TODO Auto-generated method stub
		String addtransaction =
		        "insert into transactions(memberid,bookid,issuedate,returndate,bookstatus) " +
		        "values("+memberid+","+bookid+",'"+issuedate+"',"+returndate+",'"+bookstatus+"')";
		    Connection c = DataStore.getConnection();
		    Statement s=c.createStatement();
		    int r = s.executeUpdate(addtransaction);
		    if (r > 0)
		        System.out.println("Transaction added successfully.");
		    else
		        System.out.println("Transaction not added.");
	}

	@Override
	public void updateTransaction(int tranid) throws SQLException {
		// TODO Auto-generated method stub
		Transaction t=new Transaction();
		String updatetran="select *from transactions where tranid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(updatetran);
		p.setInt(1, tranid);
		ResultSet r=p.executeQuery();
		if(r.next())
		{
			java.sql.Date issuedate=r.getDate(4);
			java.sql.Date returnDate=r.getDate(5);
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nMemberId: "+r.getString(2)+
					"\nBookId: "+r.getString(3)+
					"\nIssueDate: "+issuedate+
					"\nReturnDate: "+returnDate+
					"\nFine: "+r.getInt(6)+
					"\nStatus: "+r.getString(7)+"\n");
		while(true)
		{
			Scanner so=new Scanner(System.in);
				System.out.println("Which you want change in this Transaction id.\n1.MemberId\n2.BookId\n3.IssuedDate\n4.ReturnDate\n5.Fine\n6.BookStatus\n7.Exit");
				int choose=so.nextInt();
				so.nextLine();
				switch(choose)
				{
				case 1:System.out.println("Enter new member id.");
				int memberid=so.nextInt();
				PreparedStatement p1=c.prepareStatement("update transactions set memberid="+memberid+" where tranid=?;");
				p1.setInt(1, tranid);
				int r1=p1.executeUpdate();
				if(r1>0)
					System.out.println("✅ Member Id Updated.");
				else System.out.println("❌ Member Id Not Updated.");
				break;
				case 2:System.out.println("Enter new book id.");
				int bookid=so.nextInt();
				PreparedStatement p2=c.prepareStatement("update transactions set bookid="+bookid+" where tranid=?;");
				p2.setInt(1, tranid);
				int r2=p2.executeUpdate();
				if(r2>0)
					System.out.println("✅ Book Id Updated.");
				else System.out.println("❌ Book Id Not Updated.");
				break;
				case 3:System.out.println("Enter new issue date yyyy-MM-dd.");
				String issuedate1=so.next();
				java.sql.Date sqlDate = java.sql.Date.valueOf(issuedate1);
				PreparedStatement p3=c.prepareStatement("update transactions set issuedate='"+sqlDate+"' where tranid=?;");
				p3.setInt(1, tranid);
				int r3=p3.executeUpdate();
				if(r3>0)
					System.out.println("✅ Issued Date Updated.");
				else System.out.println("❌ Issued Date Not Updated.");
				break;
				case 4:System.out.println("Enter new return date yyyy-MM-dd.");
				String returndate1=so.next();
				java.sql.Date sqlDate1 = java.sql.Date.valueOf(returndate1);
				PreparedStatement p4=c.prepareStatement("update transactions set returndate='"+sqlDate1+"' where tranid=?;");
				p4.setInt(1, tranid);
				int r4=p4.executeUpdate();
				if(r4>0)
					System.out.println("✅ Return Date Updated.");
				else System.out.println("❌ Return Date Not Updated.");
				break;
				case 5:System.out.println("Enter new fine.");
				int fine=so.nextInt();
				PreparedStatement p5=c.prepareStatement("update transactions set fine="+fine+" where tranid=?;");
				p5.setInt(1, tranid);
				int r5=p5.executeUpdate();
				if(r5>0)
					System.out.println("✅ Fine Updated.");
				else System.out.println("❌ Fine Not Updated.");
				break;
				case 6:System.out.println("Enter new book status.");
				String bookstatus=so.nextLine();
				PreparedStatement p6=c.prepareStatement("update transactions set bookstatus='"+bookstatus+"' where tranid=?;");
				p6.setInt(1, tranid);
				int r6=p6.executeUpdate();
				if(r6>0)
					System.out.println("✅Book Status Updated.");
				else System.out.println("❌Book Status Not Updated.");
				break;
				case 7:return;
				default:System.out.println("Invalid Inputs.");
				}
		}
		}
		else {
			System.out.println("Transaction Id Not Found.");
		}
		c.close();
		
	}

	@Override
	public void getAllTransactions() throws SQLException {
		// TODO Auto-generated method stub
		String getalltran="select *from transactions;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(getalltran);
		while(r.next())
		{
			java.sql.Date issuedate=r.getDate(4);
			java.sql.Date returnDate=r.getDate(5);
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nMemberId: "+r.getString(2)+
					"\nBookId: "+r.getString(3)+
					"\nIssueDate: "+issuedate+
					"\nReturnDate: "+returnDate+
					"\nFine: "+r.getInt(6)+
					"\nStatus: "+r.getString(7)+"\n");
		}
		c.close();
	}

	@Override
	public void getTransactionsByMember(int memberid) throws SQLException {
		// TODO Auto-generated method stub
		String gettranBymember="select *from transactions where memberid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(gettranBymember);
		p.setInt(1, memberid);
		ResultSet r=p.executeQuery();
		r.next();
		String returnDate1="";
		java.sql.Date issueDate = r.getDate(4);
		java.sql.Date returnDate = r.getDate(5);
		if(returnDate==null)
			returnDate1="No Return.";
		else returnDate1=returnDate.toString();
		System.out.println("TransactionId: "+r.getInt(1)+
				"\nMemberId: "+r.getInt(2)+
				"\nBookId: "+r.getInt(3)+
				"\nIssueDate: "+issueDate+
				"\nReturnDate: "+returnDate1+
				"\nFine: "+r.getInt(6)+
				"\nStatus: "+r.getString(7)+"\n");		
		c.close();
	}
	@Override
	public void getTransactionsByBook(int bookId) throws SQLException{
		// TODO Auto-generated method stub
		String gettranBymember="select *from transactions where bookid=?";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(gettranBymember);
		p.setInt(1, bookId);
		ResultSet r=p.executeQuery();
		r.next();
		java.sql.Date issueDate = r.getDate(4);
		java.sql.Date returnDate = r.getDate(5);
		String returnDate1="";
		if(returnDate==null)
			returnDate1="No Return.";
		else returnDate1=returnDate.toString();
		System.out.println("TransactionId: "+r.getInt(1)+
				"\nMemberId: "+r.getInt(2)+
				"\nBookId: "+r.getInt(3)+
				"\nIssueDate: "+issueDate+
				"\nReturnDate: "+returnDate1+
				"\nFine: "+r.getInt(6)+
				"\nStatus: "+r.getString(7)+"\n");	
		c.close();
	}

	@Override
	public void ReturnedBooks() throws SQLException {
		// TODO Auto-generated method stub
		String Query="select *from transactions where bookstatus like '%return%'";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
		while(r.next())
		{
			java.sql.Date issueDate = r.getDate(4);
			java.sql.Date returnDate = r.getDate(5);
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nBookId: "+r.getInt(2)+
					"\nMemberId: "+r.getInt(3)+
					"\nIssueDate: "+issueDate+
					"\nReturnDate: "+returnDate+
					"\nFine: "+r.getInt(6)+
					"\nStatus: "+r.getString(7));
		}
		r.close();	
	}
	@Override
	public void IssuedBooks(){
		// TODO Auto-generated method stub
		String Query="select *from transactions where bookstatus like '%Issue%'";
		try {
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
	    r=s.executeQuery(Query);
		while(r.next())
		{
			java.sql.Date issueDate = r.getDate(4);
			java.sql.Date returnDate = r.getDate(5);
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nMemberId: "+r.getInt(2)+
					"\nBookId: "+r.getInt(3)+
					"\nIssueDate: "+issueDate+
					"\nReturnDate: "+"Not return"+
					"\nFine: "+r.getInt(6)+
					"\nStatus: "+r.getString(7)+"\n");
		}
		}
		catch(Exception e)
		{
			System.out.println("Book not found.");
		}
	}

	@Override
	public void getViewAllTransaction() throws SQLException {
		// TODO Auto-generated method stub
		String Query="select *from transactions;";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
		while(r.next())
		{
			java.sql.Date issueDate = r.getDate(4);
			java.sql.Date returnDate = r.getDate(5);
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nMemberId: "+r.getInt(2)+
					"\nBookId: "+r.getInt(3)+
					"\nIssueDate: "+issueDate+
					"\nReturnDate: "+returnDate+
					"\nFine: "+r.getInt(6)+
					"\nStatus: "+r.getString(7)+"\n");
		}
		r.close();
	}

}
