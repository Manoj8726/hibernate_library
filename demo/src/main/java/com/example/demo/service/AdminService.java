package com.example.demo.service;

import com.example.demo.dao.BookDAO;
import com.example.demo.model.Book;

public class AdminService {

      private BookDAO dao = new BookDAO();

    public void addBook(Book b) {
        dao.saveBook(b);
        System.out.println("Book Added!");
    }

        public void removeBook(int id)
        {
          Book b = dao.get(id);
           if (b != null)
            {
               dao.deleteBook(b);
               System.out.println("Removed!");
            }
        }



    public void updatePrice(int id, double price) {
        Book b = dao.get(id);
        if (b != null) {
            b.setPrice(price);
            dao.updateBook(b);
            System.out.println("Updated!");
        }
    }


    public void search(int id) {
        Book b = dao.get(id);
        if (b != null) System.out.println(b);
        else System.out.println("Not Found!");
    }

}
