public class Book {
	int id;
	String name;
	String author;
	double price;

	public Book(int id, String name,
	            String author, double price) {
		this.id = id;
		this.name = name;
		this.author = author;
		this.price = price;
	}

	public void display() {
		System.out.println("Book ID: " + id);
		System.out.println("Name: " + name);
		System.out.println("Author: " + author);
		System.out.println("Price: " + price);
	}
}
