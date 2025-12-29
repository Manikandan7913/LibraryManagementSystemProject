package LibraryServices;

import java.sql.Date;
import java.sql.SQLException;
import model.Transaction;

public interface TransactionDao {
	void addTransaction(int memberid,int bookid,Date issuedate,Date returndate,String bookstatus,int operation) throws SQLException;
	void updateTransaction(int tranid) throws SQLException;
	void getAllTransactions() throws SQLException;
	void getViewAllTransaction() throws SQLException;
	void getTransactionsByMember(int memberId) throws SQLException;
	void getTransactionsByBook(int bookId) throws SQLException;
	void ReturnedBooks() throws SQLException;
	void IssuedBooks() throws SQLException;
	
	

}
