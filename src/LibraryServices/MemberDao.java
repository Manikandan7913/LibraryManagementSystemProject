package LibraryServices;

import java.sql.SQLException;
import model.Member;

public interface MemberDao {
	void addMember(Member member) throws SQLException;
    void removeMember(int id)throws SQLException;
    void getMemberById(int id)throws SQLException;
    void UpdateMember(int id) throws SQLException;
    void getMemberByName(String name) throws SQLException;
    void getAllMembers() throws SQLException;
    void viewmyTransaction(int memberid) throws SQLException;
    

}
