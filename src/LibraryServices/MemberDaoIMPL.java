package LibraryServices;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import Utility.DataStore;
import model.Member;
import model.Transaction;

public class MemberDaoIMPL implements MemberDao{

	@Override
	public void addMember(Member member) throws SQLException {
		// TODO Auto-generated method stub
		String addmemeber="insert into members(memberid,membername,membermail,memberphno)"
				+ " values(?,?,?,?);";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(addmemeber);
		p.setInt(1, member.getuserid());
		p.setString(2, member.getusername());
		p.setString(3, member.getuseremail());
		p.setString(4, member.getPhno());
		int r=p.executeUpdate();
		if(r>0)
			System.out.println("Member added.");
		else System.out.println("Member not added.");
	}

	@Override
	public void removeMember(int id) throws SQLException {
		// TODO Auto-generated method stub
		Member m=new Member();
		m.setid(id);
		String removemember="delete from members where memberid="+m.getuserid()+" and memberid not in(select memberid from transactions);";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		int r=s.executeUpdate(removemember);
		if(r>0)
		System.out.println("Member removed..");
		else System.out.println("Member not found.");
		
	}

	@Override
	public void getMemberById(int id) throws SQLException {
		// TODO Auto-generated method stub
		Member m=new Member();
		m.setid(id);
		System.out.println(m.getuserid());
		String getmemberbyid="select *from members where memberid=?";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(getmemberbyid);
		p.setInt(1, m.getuserid());
		ResultSet r=p.executeQuery();
		r.next();
		System.out.println("MemberId: "+r.getInt(1)+
				"\nMemberName: "+r.getString(2)+
				"\nMemberMail: "+r.getString(3)+
				"\nMemberPhoneNo: "+r.getString(4)+
				"\n");
		c.close();	
	}

	@Override
	public void getAllMembers() throws SQLException {
		// TODO Auto-generated method stub
		String Query="select *from members";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
		while(r.next())
		{
			System.out.println("MemberId: "+r.getInt(1)+
					"\nMemberName: "+r.getString(2)+
					"\nMemberMail: "+r.getString(3)+
					"\nMemberPhoneNo: "+r.getString(4)+
					"\n");
		}
		c.close();
	}

	@Override
	public void UpdateMember(int id) throws SQLException {
		// TODO Auto-generated method stub
		String Query="select *from members where memberid="+id+";";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
		if(r.next()) {
			Scanner so = new Scanner(System.in);
            while (true) {
                System.out.println("Which you want update In this id member.\n1.Name\n2.Mail\n3.PhoneNo\n4.Exit");
                int choose = so.nextInt();
                so.nextLine(); // clear buffer

                switch (choose) {
                    case 1:
                        System.out.println("Enter new name to change:");
                        String newTittle = so.nextLine();
                        int r1=s.executeUpdate("update members set membername='"+newTittle+"' where memberid="+id+";");
                        if(r1>0)
                        System.out.println("✅ Name Updated.");
                        else System.out.println("❌ Name Not Update. ");
                        break;

                    case 2:
                        System.out.println("Enter new mail to change:");
                        String newAuthor = so.nextLine();
                        int r2=s.executeUpdate("update members set membermail='"+newAuthor+"' where memberid="+id+";");
                        if(r2>0)
                        System.out.println("✅ Mail Updated.");
                        else System.out.println("❌ Mail Not Update. ");
                        break;

                    case 3:
                        System.out.println("Enter new phno to change:");
                        String Copies = so.nextLine();
                        int r3=s.executeUpdate("update members set memberphno="+Copies+" where memberid="+id+";");
                        if(r3>0)
                        System.out.println("✅ PhoneNo Updated.");
                        else System.out.println("❌ PhoneNo Not Update. ");
                        break;

                    case 4:
                        return;

                    default:
                        System.out.println("Invalid Input.");
                }
            }
		}
		else System.out.println("Member not found.");
		c.close();
	}

	@Override
	public void getMemberByName(String name) throws SQLException {
		// TODO Auto-generated method stub
		Member m=new Member();
		m.setname(name);
		String getmemberbyname="select * from members where membername=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(getmemberbyname);
		p.setString(1, m.getusername());
		ResultSet r=p.executeQuery();
		while(r.next())
		{
			System.out.println("MemberId: "+r.getInt(1)+
					"\nMemberName: "+r.getString(2)+
					"\nMemberMail: "+r.getString(3)+
					"\nMemberPhoneNo: "+r.getString(4)+
					"\n");
		}
		c.close();	
	}

	@Override
	public void viewmyTransaction(int memberid) throws SQLException{
		// TODO Auto-generated method stub
		Transaction t=new Transaction();
		t.setmemberid(memberid);
		String getmemberbyname="select * from transactions where memberid=?;";
		Connection c=DataStore.getConnection();
		PreparedStatement p=c.prepareStatement(getmemberbyname);
		p.setInt(1, t.getmemberId());
		ResultSet r=p.executeQuery();
		while(r.next())
		{
			java.sql.Date issuedate=r.getDate(4);
			java.sql.Date returnDate=r.getDate(5);
			System.out.println("TransactionId: "+r.getInt(1)+
					"\nMemberId: "+r.getString(2)+
					"\nBookId: "+r.getString(3)+
					"\nIssueDate: "+issuedate+
					"\nReturnDate: "+returnDate+
					"\nFine: "+r.getInt(6)+
					"\nStatus: "+r.getString(7)+"\n");
		}
		c.close();
	}

}
