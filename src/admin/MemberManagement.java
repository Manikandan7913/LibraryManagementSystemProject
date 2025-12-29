package admin;

import java.sql.SQLException;
import java.util.Scanner;
import LibraryServices.MemberDaoIMPL;

public class MemberManagement {
	
	public void membermanage() throws SQLException
	{
		adminservice a=new adminservice();
		System.out.println("1.GetAll Members");
		System.out.println("2.Add Member");
		System.out.println("3.Remove Member");
		System.out.println("4.Update Member");
		System.out.println("5.SearchMemberById");
		System.out.println("6.SearchMemberByName");
		System.out.println("7.Exit");
		Scanner so=new Scanner(System.in);
		int choose=so.nextInt();
		switch(choose)
		{
		case 1:new MemberDaoIMPL().getAllMembers();
		break;
		case 2:a.addmember();
		break;
		case 3:a.removemember();
		break;
		case 4:a.updatemember();
		break;
		case 5:a.SearchMemberById();
		break;
		case 6:a.SearchMemberByName();
		break;
		case 7:return;
		default:System.out.println("Invalid Inputs.");
		membermanage();
		}
		
	}

}
