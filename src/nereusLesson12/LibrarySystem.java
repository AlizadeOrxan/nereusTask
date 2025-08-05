package nereusLesson12;

public class LibrarySystem {
    public static void main(String[] args) {
        System.out.println("Kitabxana sistemine xosh gelmisiniz\n");

        Novel novel = new Novel("1984","Corc Oruell", 5,"Distopiya");
        TextBook textBook = new TextBook("Java Proqramlashdirma  " , "Ali Aliyev",10,"Bashlangic");
        Book book = new Book("Sheirler","Nizami Gencevi",3);

        novel.displayInfo();
        textBook.displayInfo();
        book.displayInfo();

        System.out.println("--- Kitab kiraye verme ---");

        Library library = new Library();

        System.out.println("Kitab kiraye verilir");

        library.lendBook(novel,3);
        System.out.println("Roman " + novel.getTitle() + " kiraye verildi " + " qalan nusxe sayi ->  " + novel.getCopyCount());

        library.lendBook(novel,6);
        System.out.println();



        library.lendBook(textBook,3);
        System.out.println("Derslik " + textBook.getTitle() + " " + " qalan nusxe sayi ->  " + textBook.getCopyCount());

        System.out.println("_________________");

        System.out.println(" Kitab geri alma |");

        library.returnBook(novel,5);

        library.returnBook(textBook,3);
        System.out.println("Derslik " + textBook.getTitle() + " geri qaytarildi " + " nusxe sayi -> "+ textBook.getCopyCount());


        System.out.println("\n Kitablarin for dongusu  ile  chapa verilmesi");
        Book[] books = {novel,textBook};

        for (Book b :  books) {
            System.out.println("_____________");
            b.displayInfo();
        }


        System.out.println("Do while ile donguler");

        int attempt = 0 ;

        do {
            attempt++;
            System.out.println("Cehd #" +  attempt);
            novel.borrow(3);



        }while (attempt < 3);







                //Roman: 1984, Müəllif: Corc Oruell, Janr: Distopiya, Nüsxə Sayı: 5 ədəd.
        //Dərslik: Java Proqramlaşdırma, Müəllif: Əli Əliyev, Səviyyə: Başlanğıc, Nüsxə Sayı: 10 ədəd.
        //Kitab: Şeirlər, Müəllif: Nizami Gəncəvi, Nüsxə Sayı: 3 ədəd.




    }

}
