package dao;

import config.DBConnection;
import controllers.BorrowController;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import models.Borrows;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.sql.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BorrowDAO {
    
    public List <Borrows> findById(int bookId, int studentId){
        
         ObservableList<Borrows> list = FXCollections.observableArrayList();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "SELECT * FROM borrows WHERE bookId = ? AND studentId = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookId);
            ps.setInt(2, studentId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                Integer borrow_id =rs.getInt("borrowId");
                Integer student_id = rs.getInt("studentId");
                Integer book_id = rs.getInt("bookId");
                LocalDate borrow_date = rs.getDate("borrowDate").toLocalDate();
                Date returnDateSql = rs.getDate("returnDate");
                LocalDate return_date = (returnDateSql != null) 
                   ? returnDateSql.toLocalDate() 
                   : null;;
                Boolean status = rs.getBoolean("status");
                Borrows b = new Borrows(borrow_id, book_id,student_id,
                        borrow_date, return_date, status);
                list.add(b);
            }
        } catch (SQLException ex) {
            Logger.getLogger(BorrowController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }
    
    public List<Borrows> findAllBorrowedBook(){
        
        ObservableList<Borrows> list = FXCollections.observableArrayList();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "SELECT * FROM books INNER JOIN borrows ON books.bookId = borrows.bookId;" ;
            Statement ps = conn.createStatement();
            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()){
                Integer borrow_id =rs.getInt("borrowId");
                Integer student_id = rs.getInt("studentId");
                Integer book_id = rs.getInt("bookId");
                LocalDate borrow_date = rs.getDate("borrowDate").toLocalDate();
                Date returnDateSql = rs.getDate("returnDate");
                LocalDate return_date = (returnDateSql != null) 
                   ? returnDateSql.toLocalDate() 
                   : null;
                Boolean status = rs.getBoolean("status");
                Borrows b = new Borrows(borrow_id, book_id,student_id,
                        borrow_date, return_date, status);
                list.add(b);
            }
        } catch (SQLException ex) {
            Logger.getLogger(BorrowController.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    public List<Borrows> findAll(){
        
        List<Borrows> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "SELECT * FROM borrows";
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery(sql);
            while(rs.next()){
                Integer borrow_id =rs.getInt("borrowId");
                Integer student_id = rs.getInt("studentId");
                Integer book_id = rs.getInt("bookId");
                LocalDate borrow_date = rs.getDate("borrowDate").toLocalDate();
                Date returnDateSql = rs.getDate("returnDate");
                LocalDate return_date = (returnDateSql != null) 
                   ? returnDateSql.toLocalDate() 
                   : null;
                Boolean status = rs.getBoolean("status");
                Borrows b = new Borrows(borrow_id, book_id,student_id,
                        borrow_date, return_date, status);
                list.add(b);
                
            }
        } catch (SQLException ex) {
            System.getLogger(BorrowDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return list;
    }
    
    public boolean insertOne(Borrows b){
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            //هنا استخدمت بريبير لانه باخد قيم من الكويري مش زي ال سيليكت ال  insert , delete , update  هدول بستخدملهم بريبير
            PreparedStatement ps =conn.prepareStatement("INSERT INTO borrows"
                    + "(bookId,studentId,borrowDate,returnDate,status) VALUES(?,?,?,?,?)");
            ps.setInt(1, b.getBookId());
            ps.setInt(2, b.getStudentId());
            ps.setString(3, b.getBorrowDate().toString());
            if (b.getReturnDate() != null) {
                ps.setDate(4, java.sql.Date.valueOf(b.getReturnDate()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }
            ps.setBoolean(5, b.getStatus());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.getLogger(BorrowDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    return false;
        
    }
    
    
    public boolean updateOne(Borrows b){
        String sql = "UPDATE borrows SET returnDate=? , status=? WHERE borrowId =?";
        Connection conn;
        try {
            conn = DBConnection.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, b.getReturnDate().toString());
            ps.setBoolean(2, b.getStatus());
            ps.setInt(3, b.getBorrowId());
            int noOfRows = ps.executeUpdate();
            return noOfRows>0;
        } catch (SQLException ex) {
            System.getLogger(BorrowDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
   }
    
    
    public boolean deleteOne(Borrows b){
        String sql = "DELETE FROM borrows WHERE borrowId=?";
        Connection conn;
        try {
            conn = DBConnection.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, b.getBorrowId());
            int noOfRows = ps.executeUpdate();
            return noOfRows > 0;
        } catch (SQLException ex) {
            System.getLogger(BorrowDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }
    
}
