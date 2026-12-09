import java.util.*;
public class LibraryManagementSystem {

	static ArrayList<Book> books = new ArrayList<>();
	static Scanner sc = new Scanner(System.in);

	// CREATE
	static void addBook() {

		System.out.print("Enter Book ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		if (findBook(id) != null) {
			System.out.println("Book ID Already Exists!");
			return;
		}

		System.out.print("Enter Book Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Author Name: ");
		String author = sc.nextLine();

		System.out.print("Enter Price: ");
		double price = sc.nextDouble();

		books.add(new Book(id, name, author, price));

		System.out.println("Book Added Successfully!");
	}

	// READ
	static void displayBooks() {

		if (books.isEmpty()) {
			System.out.println("No Books Available!");
			return;
		}

		for (Book b : books) {
			b.display();
		}
	}

	// SEARCH
	static Book findBook(int id) {

		for (Book b : books) {
			if (b.id == id) {
				return b;
			}
		}

		return null;
	}

	// UPDATE
	static void updateBook() {

		System.out.print("Enter Book ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		Book b = findBook(id);

		if (b == null) {
			System.out.println("Book Not Found!");
			return;
		}

		System.out.print("Enter New Name: ");
		b.name = sc.nextLine();

		System.out.print("Enter New Author: ");
		b.author = sc.nextLine();

		System.out.print("Enter New Price: ");
		b.price = sc.nextDouble();

		System.out.println("Book Updated Successfully!");
	}

	// DELETE
	static void deleteBook() {

		System.out.print("Enter Book ID: ");
		int id = sc.nextInt();

		Book b = findBook(id);

		if (b == null) {
			System.out.println("Book Not Found!");
			return;
		}

		books.remove(b);

		System.out.println("Book Deleted Successfully!");
	}

	// MAIN METHOD
	public static void main(String[] args) {

		while (true) {

			System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
			System.out.println("1. Add Book");
			System.out.println("2. Display Books");
			System.out.println("3. Update Book");
			System.out.println("4. Delete Book");
			System.out.println("5. Search Book");
			System.out.println("6. Exit");

			System.out.print("Enter Choice: ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				addBook();
				break;

			case 2:
				displayBooks();
				break;

			case 3:
				updateBook();
				break;

			case 4:
				deleteBook();
				break;

			case 5:
				System.out.print("Enter Book ID: ");
				int id = sc.nextInt();

				Book b = findBook(id);

				if (b != null) {
					b.display();
				} else {
					System.out.println("Book Not Found!");
				}
				break;

			case 6:
				System.out.println("Thank You!");
				sc.close();
				return;

			default:
				System.out.println("Invalid Choice!");
			}
		}
	}
}
