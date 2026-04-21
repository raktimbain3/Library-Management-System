import java.util.*;

//Abstraction
abstract class Person{
    private String name;
    private int id;

    public Person(String name, int id){
        this.name = name;
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public int getId(){
        return id;
    }

    public abstract void displayInfo();
}

//Inheritance & Polymorphism
class Member extends Person{
    private ArrayList<Book> borrowedBooks;

    public Member(String name, int id){
        super(name, id);
        borrowedBooks = new ArrayList<>();
    }

    public ArrayList<Book> getBorrowedBooks(){
        return borrowedBooks;
    }

    @Override
    public void displayInfo(){
        System.out.println("Member: " + getName() + "\n" + "ID: " + getId());
    }
}

//Encapsulation
class Book{
    private String title;
    private int totalCopies;
    private int availableCopies;

    public Book(String title, int copies){
        this.title = title;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    public String getTitle(){
        return title;
    }
    public int getAvailableCopies(){
        return availableCopies;
    }

    public boolean isAvailable(){
        return availableCopies > 0;
    }

    public void issueBook(){
        if (availableCopies > 0) {
            availableCopies--;
        }
    }

    public void returnBook(){
        if (availableCopies < totalCopies){
            availableCopies++;
        }
    }
}

//Abstraction (Interface)
interface LibraryService{
    void issueBook(int index, Member user);
    void returnBook(Member user, int index);
}

//Polymorphism (Implementation)
class Library implements LibraryService{
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library(){
        books = new ArrayList<>();
        members = new ArrayList<>();

        books.add(new Book("Java Basics", 3));
        books.add(new Book("Data Structures", 3));
        books.add(new Book("Algorithms", 3));
        books.add(new Book("Operating Systems", 3));
        books.add(new Book("Database Systems", 3));
    }

    public Member getOrCreateMember(String name, int id){
        for (Member m : members){
            if (m.getId() == id){
                return m;
            }
        }
        Member newMember = new Member(name, id);
        members.add(newMember);
        return newMember;
    }

    public void showBooks() {
        System.out.println("\nBook List:");
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            System.out.println(i + ". " + b.getTitle() +"(Copies: " + b.getAvailableCopies() + ")" + (b.isAvailable() ? "" : "(Unavailable)"));
        }
    }

    @Override
    public void issueBook(int index, Member user){
        if (index < 0 || index >= books.size()){
            System.out.println("Invalid index!");
            return;
        }

        Book b = books.get(index);

        if (b.isAvailable()){
            b.issueBook();
            user.getBorrowedBooks().add(b);
            System.out.println("Book issued: " + b.getTitle());
        } else {
            System.out.println("No copies available!");
        }
    }

    public void showUserBooks(Member user) {
        System.out.println("\nYour Books:");
        if (user.getBorrowedBooks().isEmpty()) {
            System.out.println("No books borrowed.");
            return;
        }

        for (int i = 0; i < user.getBorrowedBooks().size(); i++) {
            System.out.println(i + ". " +
                    user.getBorrowedBooks().get(i).getTitle());
        }
    }

    @Override
    public void returnBook(Member user, int index) {
        if (user.getBorrowedBooks().isEmpty()) {
            System.out.println("You have no books to return!");
            return;
        }

        if (index < 0 || index >= user.getBorrowedBooks().size()) {
            System.out.println("Invalid selection!");
            return;
        }

        Book b = user.getBorrowedBooks().get(index);
        b.returnBook();
        user.getBorrowedBooks().remove(index);

        System.out.println("Book returned: " + b.getTitle());
    }
}

//Main Class
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true){
            System.out.println("====Raktim's Library====");
            System.out.print("Enter your Name: ");
            String name = sc.nextLine();
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            Member user = lib.getOrCreateMember(name, id);
            user.displayInfo();

            while (true){
                System.out.println("\n===== MAIN MENU =====");
                System.out.println("1. Show Books");
                System.out.println("2. Issue Book");
                System.out.println("3. My Books");
                System.out.println("4. Return Book");
                System.out.println("5. Change User");
                System.out.println("6. Exit");
                System.out.print("Choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1){
                    lib.showBooks();
                }
                else if (choice == 2){
                    lib.showBooks();
                    System.out.print("Select index: ");
                    int index = Integer.parseInt(sc.nextLine());
                    lib.issueBook(index, user);
                }
                else if (choice == 3){
                    lib.showUserBooks(user);
                }
                else if (choice == 4){
                    lib.showUserBooks(user);

                    if (user.getBorrowedBooks().isEmpty()){
                        continue;
                    }

                    System.out.print("Select index: ");
                    int index = Integer.parseInt(sc.nextLine());
                    lib.returnBook(user, index);
                }
                else if (choice == 5){
                    System.out.println("Switching user...");
                    break;
                }
                else if (choice == 6){
                    System.out.println("Remember, there is no friend as loyal as a book..\n");
                    System.out.println("Exiting the system...");
                    System.exit(0);
                }
                else{
                    System.out.println("Invalid choice!");
                }
            }
        }
    }
}