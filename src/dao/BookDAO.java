
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.sql.SQLException;

public class BookDAO {
    
    public List<Integer> getAllbooksids(){
        
        List<Integer> ids = new ArrayList<>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql ="SELECT bookId FROM books";
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery(sql);
            while(rs.next()){
                Integer book_id =rs.getInt("bookId");
                ids.add(book_id);
            }
        } catch (SQLException ex) {
            System.getLogger(BookDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return ids;
    }
    
}
