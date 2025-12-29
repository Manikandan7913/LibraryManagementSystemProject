package model;

import java.util.ArrayList;

public class Book {
	private int bookid;
	private String booktittle;
	private String bookauthor;
	private int bookcopies;
//	private int issuedcount;
	public Book(int bookid,String booktittle,String bookauthor,int bookcopies)
	{
		this.bookid=bookid;
		this.booktittle=booktittle;
		this.bookauthor=bookauthor;
		this.bookcopies=bookcopies;
//		this.issuedcount=issuedcount;	
	} 
	public Book()
	{}
	public String getbookTittle()
	{
		return booktittle;
	}
	public int getbookid()
	{
		return bookid;
	}
	public String getbookauthor()
	{
		return bookauthor;
	}
	public int getbookcopies()
	{
		return bookcopies;
	}
	public void setbooktittle(String tittle)
	{
		this.booktittle=tittle;
	}
	public void setbookid(int id)
	{
		 this.bookid=id;
		
	}
	public void setbookauthor(String author)
	{
		this.bookauthor=author;
	}
	public void setbookcopies(int copies)
	{
		this.bookcopies=copies;
	}
	public String toString()
	{
		return "BookId: "+bookid+"\nBookName: "+booktittle+"\nBookAuthor: "+bookauthor+"\nAvailableCopies: "+bookcopies+"\n";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
