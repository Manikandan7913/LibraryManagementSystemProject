package model;

import java.sql.Date;

public class Transaction {
//	private int transactionId;
	private int bookId; 
	private int memberId; 
	private Date issueDate; 
	private Date returnDate;
	private int fine;
	String bookstatus;
	public Transaction(int bookId,int memberId,
			Date issueDate,Date returnDate,String bookstatus)
	{
		
		this.bookId=bookId;
		this.memberId=memberId;
		this.issueDate=issueDate;
		this.returnDate=returnDate;
//		this.fine=fine;
		this.bookstatus=bookstatus;
	}
	public  Transaction()
	{}
//	public int gettransactionid()
//	{
//		return transactionId;
//	}
	public int getbookId()
	{
		return bookId;
	}
	public int getmemberId()
	{
		return memberId;
	}
	public Date getissueDate()
	{
		return issueDate;
	}
	public Date getreturnDate()
	{
		return returnDate;
	}
	public String getbookstatus()
	{
		return bookstatus;
	}
	public int getFine()
	{
		return fine;
	}
//	public void settransactionid(int transid)
//	{
//		this.transactionId=transid;
//	}
	public void setbookid(int bookid)
	{
		this.bookId=bookid;
	}
	public void setmemberid(int memberid)
	{
		this.memberId=memberid;
	}
	public void setissuedate(Date issuedate)
	{
		this.issueDate=issuedate;
	}
	public void setreturndate(Date returndate)
	{
		this.returnDate=returndate;
	}
	public void setfine(int fine)
	{
		this.fine=fine;
	}
	public void setbookstatus(String bookstatus)
	{
		this.bookstatus=bookstatus;
	}
//	public String toString()
//	{
//		return "TransactionId: "+transactionId+"\nBookId: "+bookId+"\nMemeberId: "
//	+memberId+"\nIssueDate: "+issueDate+"\nReturnDate: "+returnDate+"\nFine: "+fine+"\nStatus: "+bookstatus;
//	}

}
