package App;
import java.sql.SQLException;
import java.util.Scanner;
import admin.adminmenu;
import user.usermenu;
public class LIbraryApp {
	public static void main(String[] args) throws  SQLException
	{
//		C:\Users\manik\eclipse-workspace
//		This is Library Management System Project. It is a backend project.
		adminmenu admin=new adminmenu();
		usermenu user=new usermenu();
// ==============================================LibraryApp================================================
		Scanner so=new Scanner(System.in);
		System.out.println("==========LIBRARY==========");
		System.out.println("-----Main Menu-----");
		System.out.println("1.Admin\n2.User\n3.Exit");
		int choose=so.nextInt();
		switch(choose)
		{
		case 1:admin.Adminmenu();
		break;
		case 2:user.Usermenu();
		break;
		case 3:{System.out.println("Library Exit..");return;}
		default:
		System.out.println("Invalid Input.");
		LIbraryApp.main(args);
		}
	}
}