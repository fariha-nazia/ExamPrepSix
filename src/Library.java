public class Library {

    String name;
    int year;
    Book[] books;

    Library(String name, int year, Book[] books){
        this.name = name;
        this.year = year;
        this.books = books;

    }

    void displayInfo(){
        System.out.println("The " + this.name + " was constructed in "+ this.year );
        System.out.println("Books Avaiable: ");

        for(Book book : books){
            System.out.println(book.displayInfo());

        }
    }

}
