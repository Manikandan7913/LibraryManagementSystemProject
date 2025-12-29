package admin;
import java.sql.SQLException;
import java.util.Scanner;
import App.LIbraryApp;
public class adminmenu {
	public static void Adminmenu() throws SQLException
	{
		while(true)
		{
		System.out.println("1.Book Management");
		System.out.println("2.Memeber Managemeent");
		System.out.println("3.Transaction Management");
		System.out.println("4.Reports");
		System.out.println("5.Exit");
		Scanner so=new Scanner(System.in);
		int choose=so.nextInt();
		switch(choose)
		{
		case 1:new BookManagement().bookmanage();
			break;
		case 2:new MemberManagement().membermanage();
			break;
		case 3:new TransactionManagement().transactionmanage();
			break;
		case 4:new Reports().reports();
			break;
		case 5:{LIbraryApp.main(null);return;}
			default:System.out.println("Invalid Input");
			Adminmenu();
		}
		}
	}

}
