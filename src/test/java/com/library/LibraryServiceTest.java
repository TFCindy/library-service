package com.library;

import com.library.domain.Book;
import com.library.domain.Member;
import com.library.service.LibraryService;

import org.junit.*;
import static org.junit.Assert.*;

public class LibraryServiceTest {
    private LibraryService service;
    private Book book1;
    private Book book2;
    private Book book3;
    private Member member1;
    private Member member2;
    
    @Before
    public void setUp() {
        service = new LibraryService();
        book1 = new Book("ISBN001", "Java Programming", 3);
        book2 = new Book("ISBN002", "Python Basics", 1);
        book3 = new Book("ISBN003", "C++ Programming", 5);
        member1 = new Member("M001", "Alice");
        member2 = new Member("M002", "Bob");
        
        service.addBook(book1);
        service.addBook(book2);
        service.addBook(book3);
        service.addMember(member1);
        service.addMember(member2);
    }
    
    // Tests will be added one by one
        @Test
    public void testBorrowBook_SuccessfulBorrow_ReturnsTrue() {
        boolean result = service.borrowBook("M001", "ISBN001");
        assertTrue("Borrow should succeed", result);
    }
        @Test
    public void testBorrowBook_RejectWhenMemberHas3Books() {
        // Borrow 3 books
        service.borrowBook("M001", "ISBN001");
        service.borrowBook("M001", "ISBN002");
        service.borrowBook("M001", "ISBN003");
        assertEquals(3, member1.getBorrowedIsbns().size());
        
        // Try to borrow 4th book
        boolean result = service.borrowBook("M001", "ISBN001");
        assertFalse("Should reject - member already has 3 books", result);
    }

        @Test
    public void testBorrowBook_RejectWhenNoAvailableCopies() {
        // Borrow the only copy
        service.borrowBook("M001", "ISBN002");
        assertEquals(0, book2.getAvailableCopies());
        
        // Try to borrow same book with another member
        boolean result = service.borrowBook("M002", "ISBN002");
        assertFalse("Should reject - no available copies", result);
    }
        @Test
    public void testBorrowBook_RejectWhenBorrowingDuplicateBook() {
        // First borrow
        service.borrowBook("M001", "ISBN001");
        assertEquals(1, member1.getBorrowedIsbns().size());
        
        // Try to borrow same book again
        boolean result = service.borrowBook("M001", "ISBN001");
        assertFalse("Should reject - cannot borrow duplicate", result);
    }
        @Test
    public void testBorrowBook_ChangesBothMemberAndBookState() {
        // Initial state
        assertEquals(0, member1.getBorrowedIsbns().size());
        assertEquals(3, book1.getAvailableCopies());
        
        // Perform borrow
        boolean result = service.borrowBook("M001", "ISBN001");
        assertTrue(result);
        
        // Assert both changes
        assertEquals("Member list should contain 1 book", 1, member1.getBorrowedIsbns().size());
        assertTrue("Member list should contain ISBN001", member1.getBorrowedIsbns().contains("ISBN001"));
        assertEquals("Book available copies should decrease", 2, book1.getAvailableCopies());
    }
        @Test
    public void testBorrowBook_MemberWith2BooksCanStillBorrow() {
        // Get member to 2 books
        service.borrowBook("M001", "ISBN001");
        service.borrowBook("M001", "ISBN003");
        assertEquals(2, member1.getBorrowedIsbns().size());
        
        // Try to borrow third book
        boolean result = service.borrowBook("M001", "ISBN002");
        assertTrue("Should succeed - member has 2 books", result);
        assertEquals(3, member1.getBorrowedIsbns().size());
    }
        @Test
    public void testBorrowBook_MemberWith3BooksCannotBorrow() {
        // Get member to 3 books
        service.borrowBook("M001", "ISBN001");
        service.borrowBook("M001", "ISBN002");
        service.borrowBook("M001", "ISBN003");
        assertEquals(3, member1.getBorrowedIsbns().size());
        
        // Try to borrow 4th
        boolean result = service.borrowBook("M001", "ISBN001");
        assertFalse("Should fail - member has 3 books", result);
        assertEquals(3, member1.getBorrowedIsbns().size());
    }
        @After
    public void printState() {
        System.out.println("\n=== Library State After Test ===");
        System.out.println("Books:");
        for (Book b : service.getBooks().values()) {
            System.out.println("  " + b.getTitle() + ": " + b.getAvailableCopies() + "/" + b.getTotalCopies());
        }
        System.out.println("Members:");
        for (Member m : service.getMembers().values()) {
            System.out.println("  " + m.getName() + ": " + m.getBorrowedIsbns().size() + " books");
            for (String isbn : m.getBorrowedIsbns()) {
                System.out.println("    - " + isbn);
            }
        }
        System.out.println("================================");
    }
    
    @AfterClass
    public static void afterClass() {
        System.out.println("\n=== test suite finished ===");
    }
        @Test
    public void testSequence_BorrowLastCopy_Return_SecondMemberBorrows() {
        // Assertion 1: Member1 borrows the last copy
        boolean result1 = service.borrowBook("M001", "ISBN002");
        assertTrue("Member1 should borrow the last copy", result1);
        assertEquals("Book2 should have 0 copies left", 0, book2.getAvailableCopies());
        assertTrue("Member1 should have ISBN002", member1.getBorrowedIsbns().contains("ISBN002"));
        
        // Assertion 2: Member2 fails to borrow
        boolean result2 = service.borrowBook("M002", "ISBN002");
        assertFalse("Member2 should fail to borrow - no copies", result2);
        assertFalse("Member2 should not have ISBN002", member2.getBorrowedIsbns().contains("ISBN002"));
        
        // Assertion 3: Member1 returns successfully
        boolean result3 = service.returnBook("M001", "ISBN002");
        assertTrue("Member1 should return successfully", result3);
        assertEquals("Book2 should have 1 copy available", 1, book2.getAvailableCopies());
        assertFalse("Member1 should no longer have ISBN002", member1.getBorrowedIsbns().contains("ISBN002"));
        
        // Assertion 4: Member2 now succeeds
        boolean result4 = service.borrowBook("M002", "ISBN002");
        assertTrue("Member2 should now succeed", result4);
        assertEquals("Book2 should have 0 copies left", 0, book2.getAvailableCopies());
        assertTrue("Member2 should have ISBN002", member2.getBorrowedIsbns().contains("ISBN002"));
    }

        @Test
    public void testReturnBook_MemberDoesNotHaveBook_ReturnsFalse() {
        boolean result = service.returnBook("M001", "ISBN001");
        assertFalse("Should return false - member doesn't have this book", result);
        assertEquals("Book availability should remain 3", 3, book1.getAvailableCopies());
    }
}