package com.example.demo.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.example.demo.model.Book;

public class BookDAO {

     private SessionFactory factory;

    public BookDAO() {
        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Book.class)
                .buildSessionFactory();
    }



      public void saveBook(Book b) 
      {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(b);

        tx.commit();
        session.close();
      }

       public Book get(int id)
        {
        Session session = factory.openSession();
        Book b = session.get(Book.class, id);
        session.close();
        return b;
        }

          public void deleteBook(Book b) 
         {
           Session session = factory.openSession();
           Transaction tx = session.beginTransaction();

           session.delete(b);

           tx.commit();
           session.close();
          }



    public void updateBook(Book b) {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.update(b);

        tx.commit();
        session.close();
    }


}
