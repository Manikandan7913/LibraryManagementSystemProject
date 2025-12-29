package admin;

import java.sql.SQLException;
import java.util.Scanner;
import LibraryServices.BookDaoIMPL;

public class BookManagement {
	
	public void bookmanage() throws 
SQLException
	{
		adminservice a=new adminservice();
		System.out.println("1.Add Book");
		System.out.println("2.Remove Book");
		System.out.println("3.Update Book");
		System.out.println("4.Returned Books");
		System.out.println("5.GetAll Books");
		System.out.println("6.Issued Books");
		System.out.println("7.SearchBookById");
		System.out.println("8.SearchBookByTittle");
		System.out.println("9.SearchBookByAuthor");
        System.out.println("10.Exit");
		Scanner so=new Scanner(System.in);
		int choose=so.nextInt();
		switch(choose)
		{
		case 1:a.addbook();
		break;
		case 2:a.removebook();
		break;
		case 3:a.updatebook();
		break;
		case 4:a.returnedbooks();
	    break;
		case 5:new BookDaoIMPL().getAllBooks();
		break;
		case 6:a.issuedbooks();
		break;
		case 7:a.SearchBookById();
		break;
		case 8:a.SearchBookByTittle();
		break;
		case 9:a.SearchBookByAuthor();
		break;
		case 10:return;
		default:System.out.println("Invalid Inputs.");
		bookmanage();

	}
		

}
}
