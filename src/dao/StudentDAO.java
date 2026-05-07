
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ALAmiah
 */
public class StudentDAO {
     
    public List<Integer> getAllStudentsids(){
         List<Integer> ids = new ArrayList<>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql ="SELECT studentId FROM students";
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery(sql);
            while(rs.next()){
                Integer book_id =rs.getInt("studentId");
                ids.add(book_id);
            }
        } catch (SQLException ex) {
            System.getLogger(StudentDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return ids;
    }
}
