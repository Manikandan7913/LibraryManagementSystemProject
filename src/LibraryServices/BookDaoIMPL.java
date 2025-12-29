package LibraryServices;
import java.sql.*;
import java.util.Scanner;
import Utility.DataStore;
import model.Book;

public class BookDaoIMPL implements BookDao {

	@Override
	public void addBook(Book book) throws SQLException {
		// TODO Auto-generated method stub
		String addbook="insert into books(booktittle,bookauthor,copies) "
				+ "values('"+book.getbookTittle()+"','"
				+book.getbookauthor()+"',"
				+book.getbookcopies()+");";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		int rows=s.executeUpdate(addbook);
		if(rows>0)
		System.out.println("Book added successfully..");
		else System.out.println("Book not added successfully.");
		
	}

	@Override
	public void removeBook(int id) throws SQLException {
		// TODO Auto-generated method stub
		String removebook="delete from books where bookid="
		+id+
		" and bookid not in(select bookid from transactions);";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		int row=s.executeUpdate(removebook);
		if(row>0)
			System.out.println("Book removed...");
		else System.out.println("Book not removed.");
	}
	@Override
	public void updateBook(int id)throws SQLException {
		String Query="select *from books where bookid="+id+";";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
		if(r.next()) {
			Scanner so = new Scanner(System.in);
            while (true) {
                System.out.println("Which you want update In this id Book.\n1.Tittle\n2.Author\n3.Copies\n4.Exit");
                int choose = so.nextInt();
                so.nextLine(); // clear buffer

                switch (choose) {
                    case 1:
                        System.out.println("Enter new Tittle:");
                        String newTittle = so.nextLine();
                        int r1=s.executeUpdate("update books set booktittle='"+newTittle+"' where bookid="+id+";");
                        if(r1>0)
                        System.out.println("✅ Tittle Updated.");
                        else System.out.println("❌ Tittle Not Update. ");
                        break;

                    case 2:
                        System.out.println("Enter new Author:");
                        String newAuthor = so.nextLine();
                        int r2=s.executeUpdate("update books set bookauthor='"+newAuthor+"' where bookid="+id+";");
                        if(r2>0)
                        System.out.println("✅ Author Updated.");
                        else System.out.println("❌ Author Not Update. ");
                        break;

                    case 3:
                        System.out.println("Enter new Copies:");
                        String Copies = so.nextLine();
                        int r3=s.executeUpdate("update books set copies="+Copies+" where bookid="+id+";");
                        if(r3>0)
                        System.out.println("✅ Copies Updated.");
                        else System.out.println("❌ Copies Not Update. ");
                        break;

                    case 4:
                        return;

                    default:
                        System.out.println("Invalid Input.");
                }
            }
		}
		else System.out.println("Book not found.");
		c.close();
		
	}

	@Override
	public void getBookById(int id) throws SQLException {
		// TODO Auto-generated method stub
		String Query="select *from books where bookid="+id+";";
		Connection c=DataStore.getConnection();
		Statement s=c.createStatement();
		ResultSet r=s.executeQuery(Query);
		if(r.next())
		{
		System.out.println("Bookid: "+r.getInt(1)+
				"\nBookTittle: "+r.getString(2)+
				"\nBookAuthor: "+r.getString(3)+
				"\nBookCopies: "+r.getInt(4)+"\n");	
		}
		else {
			System.out.println("Book not found.");
		}
		c.close();
	}
	
	@Override
	public void getAllBooks() throws SQLException {
		// TODO Auto-generated method stub
	    String query="select *from books;";
	    Connection c=DataStore.getConnection();
	    Statement s=c.createStatement();
	    ResultSet r=s.executeQuery(query);
	    System.out.println("Books List: ");
	    while(r.next())
	    {
	    	System.out.println("Bookid: "+r.getInt(1)+
	    			"\nBookTittle: "+r.getString(2)+
	    			"\nBookAuthor: "+r.getString(3)+
	    			"\nBookCopies: "+r.getInt(4)+
	    			"\n");
	    }
	    c.close();
	}
	
	@Override
	public void searchByTitle(String tittle){
		// TODO Auto-generated method stub
		 String query="select *from books where booktittle='"+tittle+"';";
			try {
				Connection c = DataStore.getConnection();
				Statement s=c.createStatement();
				ResultSet r=s.executeQuery(query);
				r.next();
			    System.out.println("Bookid: "+r.getInt(1)+
		    			"\nBookTittle: "+r.getString(2)+
		    			"\nBookAuthor: "+r.getString(3)+
		    			"\nBookCopies: "+r.getInt(4)+"\n");    
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				System.out.println("Book not found");
			}	
	}
	
	@Override
	public void searchByAuthor(String author){
		// TODO Auto-generated method stub
		String query="select *from books where bookauthor='"+author+"';";
		try {
			Connection c = DataStore.getConnection();
			Statement s=c.createStatement();
			ResultSet r=s.executeQuery(query);
			r.next();
		    System.out.println("Bookid: "+r.getInt(1)+
	    			"\nBookTittle: "+r.getString(2)+
	    			"\nBookAuthor: "+r.getString(3)+
	    			"\nBookCopies: "+r.getInt(4)+"\n");    
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("Book not found");
		}	
		
	}

}
