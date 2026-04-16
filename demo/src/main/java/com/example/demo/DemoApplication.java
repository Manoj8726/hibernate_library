package com.example.demo;

import java.util.Scanner;


import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.model.Book;
import com.example.demo.model.Member;
import com.example.demo.service.AdminService;
import com.example.demo.service.MemberService;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
        AdminService admin = new AdminService();
		MemberService member = new MemberService();
        

        while (true) {

            System.out.println("\n1.Admin 2.Member 3.Register 4.Exit");
            int ch = sc.nextInt();
			

            switch (ch) {

                case 1:
                    System.out.println("1.Add 2.Remove 3.Update 4.Search ");

                    int a = sc.nextInt();
					sc.nextLine();


                    if (a == 1)
					{  
                        System.out.println("Enter Book Name:");
                        String name = sc.nextLine();

                        System.out.println("Enter Author Name:");
                        String author = sc.nextLine();

                        System.out.println("Enter Price:");
                        double price = sc.nextDouble();

                        admin.addBook(new Book( name, author, price));
					}
					 else if (a == 2)
					{
						System.out.println("Enter the Book ID to delete ");
					    int bookid = sc.nextInt();
                        admin.removeBook(bookid);
					}
					 else if (a == 3)
					 {
						System.out.println("Enter the Book ID to update ");
						int id = sc.nextInt();
						System.out.println("Enter the New Price:");
						double price = sc.nextDouble();
                        admin.updatePrice(id, price);
					 }
					   else if (a == 4)
					   {
						System.out.println("Enter the Book ID to search ");
						int bookId = sc.nextInt();
                        admin.search(bookId);
					   }
					   break;
				


                case 2:
                    
                    System.out.println("1.Issue 2.Return");
                    int m = sc.nextInt();

                    if (m == 1)
					{
						System.out.println("Enter the Member ID");
						int mid = sc.nextInt();
						System.out.println("Enter the Book ID");
						int bookId=sc.nextInt();
                        member.issueBook(mid, bookId);
					}
                    else
					{
						System.out.println("Enter the Book ID");
						int bookID=sc.nextInt();
                        member.returnBook(bookID);
					}
                    break;

			     case 3:
					sc.nextLine();
					System.out.println("Enter the member name");
					String mname= sc.nextLine();
					System.out.println("Enter the phone number");
					String mphone = sc.nextLine();
                    member.register(new Member( mname, mphone));
                    break;

				case 4:
                    System.exit(0);
}
	        }

}
}
