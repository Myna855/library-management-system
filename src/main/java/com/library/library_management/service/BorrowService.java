package com.library.library_management.service;

import com.library.library_management.entity.BorrowRecord;
import com.library.library_management.entity.Book;
import com.library.library_management.repository.BorrowRecordRepository;
import com.library.library_management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BorrowService {

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    // ISSUE BOOK
    public BorrowRecord issueBook(int bookId, int memberId, LocalDate dueDate){

        Book book = bookRepository.findById(bookId).orElse(null);

        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            bookRepository.save(book);

            BorrowRecord record = new BorrowRecord();
            record.setBookId(bookId);
            record.setMemberId(memberId);

            record.setBorrowDate(LocalDate.now());
            record.setDueDate(dueDate); // ✅ custom due date
            record.setReturnDate(null);
            return borrowRecordRepository.save(record);
        }

        return null;
    }

    // RETURN BOOK
    public BorrowRecord returnBook(int recordId) {

        BorrowRecord record = borrowRecordRepository.findById(recordId).orElse(null);

        if (record != null && record.getReturnDate() == null) {

            record.setReturnDate(LocalDate.now()); // ✅ actual return

            Book book = bookRepository.findById(record.getBookId()).orElse(null);
            if (book != null) {
                book.setAvailable(true);
                bookRepository.save(book);
            }

            return borrowRecordRepository.save(record);
        }

        return null;
    }
}