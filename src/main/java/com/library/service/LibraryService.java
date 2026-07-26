package com.library.service;

import com.library.domain.Book;
import com.library.domain.Member;

import java.util.*;

public class LibraryService {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    
    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }
    
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }
    
      public boolean borrowBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);
        
        if (member == null || book == null) {
            return false;
        }
        
        if (member.getBorrowedIsbns().size() >= 3) {
            return false;
        }
        
        if (member.getBorrowedIsbns().contains(isbn)) {
            return false;
        }
        
        if (book.getAvailableCopies() <= 0) {
            return false;
        }
        
        // RESTORED
        member.getBorrowedIsbns().add(isbn);
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        return true;
    }
    
    public boolean returnBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        Book book = books.get(isbn);
        
        if (member == null || book == null) {
            return false;
        }
        
        if (!member.getBorrowedIsbns().contains(isbn)) {
            return false;
        }
        
        member.getBorrowedIsbns().remove(isbn);
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        return true;
    }
    
    public Map<String, Book> getBooks() {
        return books;
    }
    
    public Map<String, Member> getMembers() {
        return members;
    }
}