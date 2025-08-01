package bookregistration.book;

import java.util.Scanner;

public class Library 
{

	public static void main(String[] args) {
    Bookregistration lib=new Bookregistration();
    Scanner sc=new Scanner(System.in);
    while(true)
    {
    	System.out.println("\n 1.Add Book");
    	System.out.println("2.Remove Book");
    	System.out.println(" 3.Search Book");
    	System.out.println(" 4.Display Book");
    	System.out.println(" 5.Exit Book");
    	System.out.println("Ente your Choice");
    	int ch=sc.nextInt();
    	sc.nextLine();
    	switch (ch) 
    	{
    	
		case 1: {
			
			lib.addBook();
			break;
		}
		
		case 2:
		{
			System.out.println("Enter the isbn number to be deleted");
			String isbn=sc.nextLine();
			lib.removebook(isbn);
			break;
		}
		case 3:
		{
			System.out.println("Enter the isbn number to serach");
			String str=sc.nextLine();
			Book b=lib.search(str);
			if(b!=null)
			{
				System.out.println(b);
			}
			else
				System.out.println("not found");
			break;
		}
		case 4:
		{
			lib.printall();
			break;
		}
		
		case 5:
		{
			System.exit(0);
			sc.close();
			break;
		}
		default:
			System.out.println("Please enter Correct choice");
		}
    	
    }

	}

}
