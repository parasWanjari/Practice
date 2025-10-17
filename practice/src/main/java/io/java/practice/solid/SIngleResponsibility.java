package io.java.practice.solid;

public class SIngleResponsibility {

    private String bookName;
    private int quantity;
    private String description;

    public void saveBook(){
        System.out.println("method to save books");
    }

    public void getBook(){
        System.out.println("method to get book");
    }


    //these method is breaking this principle, here invoice method should be in another
    // class whicch will handle all invoice related transactions
    public void printBookInvoice(){
        System.out.println("printing invoice of book");
    }
}
