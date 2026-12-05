package Workshop_week1;
class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book [Title: " + title + ", Author: " + author + ", Year: " + year + "]";
    }
}

public class q11 {
	public static void main(String[] args) {
        Book book1 = new Book("Muna Madan", "Laxmi Prasad Devkota", 1936);
        Book book2 = new Book("Clean Code", "Robert C. Martin", 2008);

        System.out.println(book1);
        System.out.println(book2);
    }

}
