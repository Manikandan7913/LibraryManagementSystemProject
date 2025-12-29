package admin;

import java.sql.SQLException;
import java.util.Scanner;

public class Reports {
	
	public void reports() throws SQLException
	{
		while(true)
		{
			adminservice a=new adminservice();
			System.out.println("1.Get Total Book Count");
			System.out.println("2.Get Total Members Count");
			System.out.println("3.Get Total Issued Books Count");
			System.out.println("4.Get Total Returned Books Count");
			System.out.println("5.Get Total Available Books Count");
			System.out.println("6.Get Total Transaction Count");
			System.out.println("7.Exit.");
			Scanner so=new Scanner(System.in);
			int choose=so.nextInt();
			switch(choose)
			{
			case 1:a.getTotalBookCounts();
				break;
			case 2:a.getTotalMemberCounts();
				break;
			case 3:a.getTotalIssuedBooks();
				break;
			case 4:a.gettotalReturnedBooks();
				break;
			case 5:a.getTotalAvailableBooks();
			    break;
			case 6:a.gettotalTransactionCounts();
			case 7:return;
				default:System.out.println("Invalid Inputs.");
				
			
			}
		}
	}

}
