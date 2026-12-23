package labprograms;

class book {
    int bookid;
    String bookName;
    String author;
    double price;

    book(){
        bookid = 101;
        bookName = "unknow";
        author = "unknow";
        price = 0.0;
    }
    book(int bookid, String bookName, String author , double price){
        this.bookid = bookid;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }
    book(int bookid, String bookName){
        this.bookid = bookid;
        this.bookName = bookName;
        this.author = "not assigned";
        this.price = 0.0;
    }
    book(int bookid, String bookName, String author){
        this.bookid = bookid;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }
    void display(){
        System.out.println("bookid:"+bookid);
        System.out.println("bookName:"+bookName);
        System.out.println("author:"+author);
        System.out.println("price:"+price);
        System.out.println("-------------------------");
    }
}

public class bookdriver {
    static void main(String[] args) {
        book b1 = new book();
        book b2 = new book( 102, "java programming", "james gosling", 650.50);
        book b3 = new book( 103, "python programming");
        book b4 = new book( 104, "effective java","joshua bloch");


        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}
