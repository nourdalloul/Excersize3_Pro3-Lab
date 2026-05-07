/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;

/**
 *
 * @author ALAmiah
 */
public class Borrows {
    
     private int studentId;
     private int bookId;
     private int borrowId;
     private LocalDate borrowDate;
     private LocalDate returnDate;
     private boolean status;

    public Borrows(int borrowId ,int bookId,int studentId, LocalDate borrowDate, LocalDate returnDate, boolean status) {
        this.studentId = studentId;
        this.bookId = bookId;
        this.borrowId = borrowId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public Borrows() {}

    public Borrows(int studentId, int bookId, LocalDate borrowDate) {
        this.studentId  = studentId;
        this.bookId     = bookId;
        this.borrowDate = borrowDate;
    }
    
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getBorrowId() {
        return borrowId;
    }

    public void setBorrowId(int borrowId) {
        this.borrowId = borrowId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean getStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Borrows{" + "studentId=" + studentId + ", bookId=" + bookId + ", borrowId=" + borrowId + ", borrowDate=" + borrowDate + ", returnDate=" + returnDate + ", status=" + status + '}';
    }
}
