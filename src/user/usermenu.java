package user;

import java.sql.SQLException;
import java.util.Scanner;
import App.LIbraryApp;
import LibraryServices.BookDaoIMPL;

public class usermenu {
	public static void Usermenu() throws SQLException
	{
		userservice u=new userservice();
		while(true)
		{
		System.out.println("1.View Books");
		System.out.println("2.Borrow Book");
		System.out.println("3.Return Book");
		System.out.println("4.Borrowed Book");
		System.out.println("5.Checking My Fines");
		System.out.println("6.Search Book ById");
		System.out.println("7.Search Book ByTittle");
		System.out.println("8.Search Book ByAuthor");
		System.out.println("9.View MyTransaction");
		System.out.println("10.Exit");
		Scanner so=new Scanner(System.in);
		int choose=so.nextInt();
		so.hasNextLine();
//		so.next();
		switch(choose)
		{
		case 1:new BookDaoIMPL().getAllBooks();
			break;
		case 2:u.borrowbook();
			break;
		case 3:u.returnbook();
			break;
		case 4:u.borrowedbooks();
			break;
		case 5:u.checkingmyfines();
			break;
		case 6:u.searchbookbyid();
			break;
		case 7:u.searchbookbytittle();
			break;
		case 8:u.searchbookbyauthor();
			break;
		case 9:u.viewMyTransaction();
		    break;
		case 10:{LIbraryApp.main(null);return;}
		    default:System.out.println("Invalid Input");
		}
		}
	}

}
