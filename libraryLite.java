import java.util.*;

class InvalidPriceException extends Exception {
    public InvalidPriceException(String msg) { super(msg); }
}

abstract class Book {
    private String title;
    private double price;

    public Book(String title, double price) throws InvalidPriceException {
        if(price <= 0) throw new InvalidPriceException("Price must be positive");
        this.title = title;
        this.price = price;
    }

    public String getTitle() { return title; }
    public double getPrice() { return price; }

    public abstract void displayInfo();
}

class EBook extends Book {
    public EBook(String title, double price) throws InvalidPriceException { super(title, price); }
    public void displayInfo() {
        System.out.println("E-Book: " + getTitle() + ", Price: ₹" + getPrice());
    }
}

class PrintedBook extends Book {
    public PrintedBook(String title, double price) throws InvalidPriceException { super(title, price); }
    public void displayInfo() {
        System.out.println("Printed Book: " + getTitle() + ", Price: ₹" + getPrice());
    }
}

public class libraryLite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of books:");
        int n = Integer.parseInt(sc.nextLine());
        Book[] books = new Book[n];

        try {
            for(int i = 0; i < n; i++) {
                System.out.println("Enter type (ebook/printed):");
                String type = sc.nextLine().toLowerCase();
                System.out.println("Enter title:");
                String title = sc.nextLine();
                System.out.println("Enter price:");
                double price = Double.parseDouble(sc.nextLine());

                if(type.equals("ebook")) books[i] = new EBook(title, price);
                else if(type.equals("printed")) books[i] = new PrintedBook(title, price);
                else throw new Exception("Invalid book type");
            }

            System.out.println("\n--- Book Details ---");
            for(Book b : books) b.displayInfo();
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
