package nereusLesson12;

public class Library {

    void lendBook(BorrowAble book,int amount) {
        System.out.println("Kitab borc verilir ");
        book.borrow(amount);
    }

    void returnBook(BorrowAble book,int amount) {
        System.out.println("Kitab qaytarilir");
        book.returnBook(amount);
    }
}
