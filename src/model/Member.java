package model;

import java.util.List;

public class Member {
	private int userid;
	private String username;
	private String email;
	private String phno;
	private List<Book> borrowedbooks;
	private int totalfine;
	public Member(int userid,String username,String email,String phno)
	{
		this.userid=userid;
		this.username=username;
		this.email=email;
		this.phno=phno;
	}
	public Member(List<Book> borrowedbooks,int totalfine)
	{
		this.borrowedbooks=borrowedbooks;
		this.totalfine=totalfine;
	}
	public Member()
	{}
	public void setPhno(String phno)
	{
		this.phno=phno;
	}
	public String getPhno()
	{
		return phno;
	}
	public int getuserid()
	{
		return userid;
	}
	public int getuserfine()
	{
		return totalfine;
	}
	public String getusername()
	{
		return username;
	}
	public String getuseremail() {
		return email;
	}
	public List<Book> getborrowedbooks()
	{
		return borrowedbooks;
	}
	public void setid(int newid)
	{
		this.userid=newid;
	}
	public void setname(String newname)
	{
		this.username=newname;
	}
	public void setmail(String newemail)
	{
		this.email=newemail;
	}
	public void setborrowedbooks(List<Book> borrowedbooks)
	{
		this.borrowedbooks=borrowedbooks;
	}
	public void setTotalfine(int fine)
	{
		this.totalfine=fine;
	}
	public String toString()
	{
		return "\nId: "+userid+"\nName: "+username+"\nEmail: "
	+email+"\nBorrowedBooks: "+borrowedbooks+"\nTotalFine: "+totalfine;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
