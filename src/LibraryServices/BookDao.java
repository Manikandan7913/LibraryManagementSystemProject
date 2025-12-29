package LibraryServices;
import java.sql.SQLException;
import model.Book;

public interface BookDao {
	void addBook(Book book) throws SQLException;
    void removeBook(int id) throws SQLException;
    void updateBook(int id)throws SQLException;
    void getBookById(int id) throws SQLException;
    void getAllBooks() throws SQLException;
    void searchByTitle(String title) throws  SQLException;
    void searchByAuthor(String author);

}

