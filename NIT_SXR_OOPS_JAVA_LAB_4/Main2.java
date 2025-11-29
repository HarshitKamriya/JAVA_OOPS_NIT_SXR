/* Create a class Book with fiels:Title ,author ,price
-create 2 subclass
 1) Ebook having attributes as filesize and format
 2) PrintedBook attributes as weight andshiipingcost
--Override DispalyDetails() in both sub-class
--In Main2()create a mix of Ebook and PrintedBooks and display the details
*/
class Book {
    String title;
    String author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price:" + price);
    }
}
class Ebook extends Book {
    double fileSize; 
    String format;   

    Ebook(String title, String author, double price, double fileSize, String format) {
        super(title, author, price);
        this.fileSize = fileSize;
        this.format = format;
    }

    @Override
    void displayDetails() {
        super.displayDetails();  
        System.out.println("File Size: " + fileSize + " MB");
        System.out.println("Format: " + format);
        System.out.println("------------------------");
    }
}

class PrintedBook extends Book {
    double weight;       
    double shippingCost; 

    PrintedBook(String title, String author, double price, double weight, double shippingCost) {
        super(title, author, price);
        this.weight = weight;
        this.shippingCost = shippingCost;
    }

    @Override
    void displayDetails() {
        super.displayDetails();  
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Shipping Cost: " + shippingCost + "Rupees");
        System.out.println("------------------------");
    }
}

public class Main2 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Book[] books = new Book[4];

        books[0] = new Ebook("Java Basics", "Alice Smith", 9.99, 2.5, "PDF");
        books[1] = new PrintedBook("Data Structures", "Bob Johnson", 29.99, 1.2, 4.99);
        books[2] = new Ebook("Machine Learning", "Carol King", 14.99, 3.1, "EPUB");
        books[3] = new PrintedBook("Algorithms", "David Brown", 39.99, 1.8, 5.49);

        
        for (Book b : books) {
            b.displayDetails();
        }
    }
}
