package com.library.library_management.controller;

import com.library.library_management.entity.BorrowRecord;
import com.library.library_management.repository.BorrowRecordRepository;
import com.library.library_management.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrow")
@CrossOrigin(origins = "*")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    // ISSUE
    @PostMapping("/issue")
    public BorrowRecord issueBook(
            @RequestParam int bookId,
            @RequestParam int memberId,
            @RequestParam String dueDate) {

        return borrowService.issueBook(
                bookId,
                memberId,
                java.time.LocalDate.parse(dueDate)
        );
    }

    // RETURN
    @PostMapping("/return")
    public BorrowRecord returnBook(@RequestParam int recordId) {
        return borrowService.returnBook(recordId);
    }

    // GET ALL
    @GetMapping
    public List<BorrowRecord> getAllRecords() {
        return borrowRecordRepository.findAll();
    }
}