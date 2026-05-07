package controllers;

import config.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import dao.BookDAO;
import dao.BorrowDAO;
import dao.StudentDAO;
import java.net.URL;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.sql.Date;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Borrows;

/**
 * FXML Controller class
 *
 * @author aya
 */
public class BorrowController implements Initializable {

    @FXML
    private ComboBox<Integer> booksCombobox;
    @FXML
    private ComboBox<Integer> studentsCombobox;
    @FXML
    private DatePicker borrowDate;
    @FXML
    private DatePicker returnDate;
    @FXML
    private CheckBox status;
    @FXML
    private TableView<Borrows> table;
    @FXML
    private TableColumn<Borrows, Integer> borrowIdTC;
    @FXML
    private TableColumn<Borrows, Integer> bookIdTC;
    @FXML
    private TableColumn<Borrows, Integer> studentIdTC;
    @FXML
    private TableColumn<Borrows, String> borrowDateTC;
    @FXML
    private TableColumn<Borrows, String> returnDateTC;
    @FXML
    private TableColumn<Borrows, Boolean> statusTC;
    
    BookDAO bookdao = new BookDAO();
    StudentDAO studentdao = new StudentDAO();
    BorrowDAO borrowdao = new BorrowDAO();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        borrowIdTC.setCellValueFactory(new PropertyValueFactory<>("borrowId"));
        bookIdTC.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        studentIdTC.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        borrowDateTC.setCellValueFactory(new PropertyValueFactory<>("borrowDate"));
        returnDateTC.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        
        List<Integer> ids = bookdao.getAllbooksids();
        booksCombobox.getItems().addAll(ids);
        
        List<Integer> student_ids = studentdao.getAllStudentsids();
        studentsCombobox.getItems().addAll(student_ids);
        
        table.getSelectionModel().selectedItemProperty().addListener(
                (observable,oldValue,newValue)->{
                    if(newValue == null)  return;
                    booksCombobox.setValue(newValue.getBookId());
                    studentsCombobox.setValue(newValue.getStudentId());
                    borrowDate.setValue(newValue.getBorrowDate());
                    LocalDate rd = newValue.getReturnDate();
                    if(rd != null){
                        returnDate.setValue(newValue.getReturnDate());
                    }else{
                        returnDate.setValue(null);
                    }
                    status.setSelected(newValue.getStatus());
                }
        );
  }    

    @FXML
    private void viewHandle(ActionEvent event) {
        List<Borrows> borrows = borrowdao.findAll();
        table.getItems().setAll(borrows);
    }

    @FXML
    private void borrowHandle(ActionEvent event){
        if(borrowValidor()){
            Integer book_id = booksCombobox.getSelectionModel().getSelectedItem();
            Integer student_id = studentsCombobox.getSelectionModel().getSelectedItem();
            LocalDate bd = borrowDate.getValue();
            Borrows b = new Borrows(student_id, book_id, bd);
            boolean success = borrowdao.insertOne(b);
            if(success){
                clear();
                viewHandle(event);
                showInfoAlert("success","BorrowAdded Successfully");
            }
        }else{  
            showWarningAlert(
                    "Invalid input",
                    "Missing Data",
                    "Please select book id , student id and borrow date"
            );
        }
    }

    @FXML
    private void returnHandle(ActionEvent event) {   
        Borrows b = table.getSelectionModel().getSelectedItem();
        if(b == null){
            showWarningAlert("No Selection", "No Record Selected",
                    "please select a borrow record from the table");
        }else{
            if(returnDate.getValue() == null || !status.isSelected()){
                showWarningAlert("invalid Input", "Missing data", 
                        "please select both return date and status");
            }else{
                b.setReturnDate(returnDate.getValue());
                b.setStatus(status.isSelected());
                boolean success = borrowdao.updateOne(b);
                if(success){
                    showInfoAlert("success", "book returned successfully");
                    clear();
                    viewHandle(event);
                }
            }
        }
   }

    @FXML
    private void deleteHandle(ActionEvent event) {
        Borrows b = table.getSelectionModel().getSelectedItem();
        if(b == null){
            showWarningAlert("No Selection", "No Record Selected",
                    "please select a borrow record from the table");
        }else{
            if(showConfirmationAlert("Delete Confirmation"
                    , "Are you sure",
                    "Do you want to delete this borrow record")){
                borrowdao.deleteOne(b);
                viewHandle(event);
                clear();
            }
         }
    }

    @FXML
    private void borrowedBooksHandle(ActionEvent event) {
         List<Borrows> borrows = borrowdao.findAllBorrowedBook();
         table.getItems().setAll(borrows);
    }  
    
//    @FXML
//    private void searchbyIds(ActionEvent event) {
//        Integer bookId = booksCombobox.getSelectionModel().getSelectedItem();
//        Integer studentId = studentsCombobox.getSelectionModel().getSelectedItem();
//        
//        List<Borrows> borrows = borrowdao.findById(bookId, studentId);
//        table.getItems().setAll(borrows);
//    }  
    
    // طريقة اخرى  لتنفيذ نفس الميثود 
    @FXML
    private void searchbyIds(ActionEvent event) {
        
        Integer bookId = booksCombobox.getSelectionModel().getSelectedItem();
        Integer studentId = studentsCombobox.getSelectionModel().getSelectedItem();
        
        ObservableList<Borrows> list = FXCollections.observableArrayList();
       
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            String sql = "SELECT * FROM borrows " ;
            Statement ps = conn.createStatement();
            ResultSet rs = ps.executeQuery(sql);
            boolean found = false;
            while (rs.next()){
                Integer student_id = rs.getInt("studentId");
                Integer book_id = rs.getInt("bookId");
                if(student_id.equals(studentId) && book_id.equals(bookId)){
                    Integer borrow_id = rs.getInt("borrowId");
                    LocalDate borrow_date = rs.getDate("borrowDate").toLocalDate();
                    Date returnDateSql = rs.getDate("returnDate");
                    LocalDate return_date = (returnDateSql != null) 
                       ? returnDateSql.toLocalDate() 
                       : null;
                    Boolean status = rs.getBoolean("status");
                    Borrows b = new Borrows(borrow_id, book_id,student_id,
                        borrow_date, return_date, status);
                    list.add(b);
                    found = true;
                    break;
                }
            }
            if (!found) {
               showWarningAlert("", "Message", "this student doesnt borrow this book");
            }else
                table.setItems(list);
            
        } catch (SQLException ex) {
            Logger.getLogger(BorrowController.class.getName()).log(Level.SEVERE, null, ex);
        }
       
    }
    
    
    private void showWarningAlert(String title,String header,String message){
        
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.showAndWait();
        
    }
   private void showInfoAlert(String title,String message){
        
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
   
   private boolean borrowValidor(){
       if(booksCombobox.getValue() == null || studentsCombobox.getValue() == null
               || borrowDate.getValue() == null)
           return false;
       return true;
   }
   
   private void clear(){
       booksCombobox.setValue(null);
       studentsCombobox.setValue(null);
       borrowDate.setValue(null);
       returnDate.setValue(null);
       status.setSelected(false);
   }
   
   private boolean showConfirmationAlert(String title,String header,String message){
       Alert alert =new Alert(Alert.AlertType.CONFIRMATION);
       alert.setTitle(title);
       alert.setHeaderText(header);
       alert.setContentText(message);
       Optional<ButtonType> result = alert.showAndWait();
       if(result.isPresent() && result.get() == ButtonType.OK){
           return true;
       }
       return false;
   }
       
}