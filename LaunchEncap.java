class Book {
    private int pageNum;

    // setter
    void setPageNum(int pgNum) {
        if (pgNum >= 0) {
            pageNum = pgNum;
        } else {
            System.out.println("Enter non-zero number");
        }
    }

    // getter
    int getPageNum() {
        return pageNum;
    }

    // method inside the same class
    void disp() {
        System.out.println("Page number is: " + pageNum);
    }
}

public class LaunchEncap {
    public static void main(String[] args) {
        Book book = new Book();

        book.setPageNum(55);          // invalid value
        System.out.println(book.getPageNum()); // prints 0 (default)

        book.disp(); 
    }
}
