package com.example.demo.service;

import com.example.demo.dao.BookDAO;
import com.example.demo.dao.MemberDAO;
import com.example.demo.model.Book;
import com.example.demo.model.Member;

public class MemberService {

    private MemberDAO mdao = new MemberDAO();
    private BookDAO bdao = new BookDAO();

    public void register(Member m) {
        mdao.saveMember(m);
        System.out.println("Member Registered!");
    }

    public void issueBook(int memberId, int bookId) {

        Member m = mdao.get(memberId);
        if (m == null) {
            System.out.println("Not Registered!");
            return;
        }

        Book b = bdao.get(bookId);

        if (b != null && b.getStatus().equals("Available")) {
            b.setStatus("Issued");
            bdao.updateBook(b);
            System.out.println("Book Issued!");
        }
    }

    public void returnBook(int bookId) {
        Book b = bdao.get(bookId);

        if (b != null) {
            b.setStatus("Available");
            bdao.updateBook(b);
            System.out.println("Returned!");
        }
    }

   


}