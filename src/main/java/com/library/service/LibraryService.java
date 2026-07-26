package com.library.service;

import java.util.HashMap;
import java.util.Map;

import com.library.domain.Book;
import com.library.domain.Member;

public class LibraryService {
   
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    
    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }
    
    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }
    
    // Service methods will be added next
    public boolean borrowBook(String memberId, String isbn) {
        return false; // Temporary placeholder
    }
    
    public boolean returnBook(String memberId, String isbn) {
        return false; // Temporary placeholder
    }
    
    public Map<String, Book> getBooks() {
        return books;
    }
    
    public Map<String, Member> getMembers() {
        return members;
    }
}
