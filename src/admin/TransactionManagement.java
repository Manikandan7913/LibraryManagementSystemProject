package admin;

import java.sql.SQLException;
import java.util.Scanner;

public class TransactionManagement {
	
	public void transactionmanage() throws SQLException
	{
		adminservice a=new adminservice();
		while(true)
		{
		System.out.println("1.Get ViewAll Transaction.");
		System.out.println("2.Get Transaction ByMember");
		System.out.println("3.Get Transaction ByBook");
		System.out.println("4.Get Overdue Books");
		System.out.println("5.Calculate Fine");
		System.out.println("6.ClearFine");
		System.out.println("7.Update Transaction");
		System.out.println("8.GetAll Transaction");
		System.out.println("9.Exit");
		Scanner so=new Scanner(System.in);
		int choose=so.nextInt();
		switch(choose)
		{
		case 1:a.getAllViewTransaction();
			break;
		case 2:a.getTransactionByMember();
			break;
		case 3:a.getTransactionByBook();
			break;
		case 4:a.getOverdueBooks();
			break;
		case 5:a.calculateFine();
			break;
		case 6:a.clearFine();
			break;
		case 7:a.updateTransactionById();
			break;
		case 8:a.getAllTransaction();
			break;
		case 9:return;
			default:System.out.println("Invalid Inputs.");
			transactionmanage();
		}
		}
		
	}
	

}
