package bookregistration.book;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bookregistration 
{
private HashMap<String, Book> bk=new HashMap<String, Book>();

void addBook()
{
	Scanner sc=new  Scanner(System.in);
	System.out.println("Enter the Isbn");
	String isbn=sc.nextLine();
	System.out.println("Enter the author");
	String author=sc.nextLine();
	System.out.println("Enter the Title");
	String title=sc.nextLine();
	System.out.println("Enter Year");
	String year=sc.nextLine();
	Book b=new Book(isbn, author, title, year);
	if(!bk.containsKey(isbn))
	{
		bk.put(isbn, b);
	}
	else
	{
		System.out.println("Book already Exist");
	}
}
void removebook(String isbn)
{
	if(bk.containsKey(isbn))
	{
		bk.remove(isbn);
		System.out.println("Book is removed");
	}
	else
	{
		System.out.println("No book found");
	}
	
	
}
Book search(String isbn)
{
	return bk.get(isbn);
}
void printall()
{
	for(Map.Entry<String, Book> e:bk.entrySet())
	{
		System.out.println(e.getValue());
	}
	{
		
	}
}
}
