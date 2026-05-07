
package jdbcdemo;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import config.DBConnection;
import java.sql.SQLException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class JDBCDemo extends Application{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException { 
        launch(args);
//        Connection conn =  DBConnection.getInstance().getConnection();
//        Statement stat = conn.createStatement();
//        String sql = "SELECT * FROM books";
//        ResultSet rs = stat.executeQuery(sql);
//        
//        while (rs.next()){
//            Integer bookId = rs.getInt("bookId");//هنا حسب اسماء الحقول في الداتابيز بكتب السترينغ
//            String bookTitle = rs.getString("title");
//            System.out.println(bookId + "," + bookTitle);
//        }
    }

    @Override
    public void start(Stage stage) throws Exception {
        Parent p1 = FXMLLoader.load(getClass().getResource("/views/GUI.fxml"));
        
        Scene scene = new Scene(p1);
        stage.setScene(scene);
        stage.setTitle("Library System");
        stage.show();
    }
    
}
