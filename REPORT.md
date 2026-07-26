# Library Book Lending Service - Project Report

**Repository:** https://github.com/TFCindy/library-service  
**Student:** MUNEZERO Cindy
**Date:** 2026-07-26

---

## 1. Annotations Used and Why

| Annotation | Purpose |
|------------|---------|
| `@Before` | Runs before each test to set up fresh LibraryService, Books, and Members |
| `@After` | Runs after each test to print library state for debugging |
| `@AfterClass` | Runs once after all tests to print "test suite finished" |
| `@Test` | Marks each method as a test case that JUnit should execute |

---

## 2. Partition/Boundary Tables

### Rule: Member can borrow at most 3 books

| Partition | Input | Expected | Test Method |
|-----------|-------|----------|-------------|
| Valid (0-2 books) | Member has 0 books | Can borrow | `testBorrowBook_SuccessfulBorrow_ReturnsTrue` |
| Boundary | Member has 2 books | Can borrow | `testBorrowBook_MemberWith2BooksCanStillBorrow` |
| Boundary | Member has 3 books | Cannot borrow | `testBorrowBook_MemberWith3BooksCannotBorrow` |
| Invalid (3+ books) | Member has 3 books | Cannot borrow | `testBorrowBook_RejectWhenMemberHas3Books` |

### Rule: Cannot borrow when availableCopies = 0

| Partition | Input | Expected | Test Method |
|-----------|-------|----------|-------------|
| Valid | availableCopies > 0 | Can borrow | `testBorrowBook_SuccessfulBorrow_ReturnsTrue` |
| Boundary | availableCopies = 1 | Can borrow | `testBorrowBook_SuccessfulBorrow_ReturnsTrue` |
| Boundary | availableCopies = 0 | Cannot borrow | `testBorrowBook_RejectWhenNoAvailableCopies` |

### Rule: Cannot borrow duplicate book

| Partition | Input | Expected | Test Method |
|-----------|-------|----------|-------------|
| Valid | Book not in member's list | Can borrow | `testBorrowBook_SuccessfulBorrow_ReturnsTrue` |
| Invalid | Book already borrowed | Cannot borrow | `testBorrowBook_RejectWhenBorrowingDuplicateBook` |

---

## 3. Answers to Written Questions

### Q1: Why must @BeforeClass and @AfterClass be static in JUnit 4?

**Answer:** They must be static because they run once for the entire test class before any test instances are created. JUnit creates a new instance for each test method.

### Q2: When would you use @Before instead of @BeforeClass?

**Answer:** Use `@Before` when each test needs fresh state (like new LibraryService). Use `@BeforeClass` for expensive shared setup like opening a database connection once.

### Q3: What happens to @After if the test fails — does it still run?

**Answer:** Yes, `@After` always runs regardless of test success or failure. I proved this by adding a failing test and confirming `@After` still printed library state.

### Q4: What real cleanup would @After do with a real database?

**Answer:** In a real database, `@After` would: rollback transactions, delete test data, close connections, and reset sequences to ensure test isolation.

### Q5: Why does every test need at least one assertion?

**Answer:** A test without an assertion doesn't verify anything and always passes, making it useless for detecting bugs.

---

## 4. Test Outputs

### All Tests Passing (GREEN)
T E S T S

Running com.library.LibraryServiceTest

=== Library State After Test ===
Books:
Java Programming: 3/3
Python Basics: 1/1
C++ Programming: 5/5
Members:
Alice: 0 books
Bob: 0 books
================================

=== Library State After Test ===
Books:
Java Programming: 2/3
Python Basics: 1/1
C++ Programming: 5/5
Members:
Alice: 1 books

ISBN001
Bob: 0 books
================================

... (similar output for each test)

=== test suite finished ===

Tests run: 9, Failures: 0, Errors: 0, Skipped: 0

[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
### Test Failure During Development (RED)

![Test Failure Screenshot](test-failure.png)
**Proof that tests detect bugs:** When I broke `borrowBook()` by commenting out state changes and returning `false`, all tests that expected successful borrows failed with red output. This proves my tests can catch bugs.

---

## 5. Test Methods Summary

| # | Test Method | Assertions |
|---|-------------|------------|
| 1 | `testBorrowBook_SuccessfulBorrow_ReturnsTrue` | assertTrue |
| 2 | `testBorrowBook_RejectWhenMemberHas3Books` | assertFalse, assertEquals |
| 3 | `testBorrowBook_RejectWhenNoAvailableCopies` | assertFalse, assertEquals |
| 4 | `testBorrowBook_RejectWhenBorrowingDuplicateBook` | assertFalse, assertEquals |
| 5 | `testBorrowBook_ChangesBothMemberAndBookState` | assertTrue, assertEquals |
| 6 | `testBorrowBook_MemberWith2BooksCanStillBorrow` | assertTrue, assertEquals |
| 7 | `testBorrowBook_MemberWith3BooksCannotBorrow` | assertFalse, assertEquals |
| 8 | `testSequence_BorrowLastCopy_Return_SecondMemberBorrows` | assertTrue, assertFalse, assertEquals |
| 9 | `testReturnBook_MemberDoesNotHaveBook_ReturnsFalse` | assertFalse, assertEquals |

---

## 6. Ground Rules Checklist

| Rule | Status |
|------|--------|
| ✅ Maven project with JUnit dependency | Done |
| ✅ Proper package structure | Done |
| ✅ Service method first, then tests | Done |
| ✅ Every test has at least one assertion | Done |
| ✅ Watched tests fail (screenshot proof) | Done |
| ✅ Committed after every exercise | Done |

---

**Project Completed:** 2026-07-26
