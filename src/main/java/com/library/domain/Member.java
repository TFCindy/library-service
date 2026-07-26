package com.library.domain;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private List<String> borrowedIsbns;
    
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedIsbns = new ArrayList<>();
    }
    
    public String getMemberId() {
        return memberId;
    }
    
    public String getName() {
        return name;
    }
    
    public List<String> getBorrowedIsbns() {
        return borrowedIsbns;
    }
}
    
