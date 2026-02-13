package library.java.view;

public class Menu {
    public void viewMenu(){
        System.out.println("---- SYSTEM MENU ----");
        System.out.println("1 -> REGISTER");
        System.out.println("2 -> LIST MENU");
        System.out.println("3 -> SEARCH BY ID");
        System.out.println("4 -> LEAD");
        System.out.println("5 -> RETURN BOOK");
        System.out.println("6 -> EXIT SYSTEM");
    }

      public void category(){
        System.out.println("Which category do you want register?");
        System.out.println("1 - > BOOK");
        System.out.println("2 - > HQ");
        System.out.println("3 - > MAGAZINE");
    }

    public void viewAvailable(){
        System.out.println("Available?");
        System.out.println("1 - YES ");
        System.out.println("2 - NO");
    }

    public void viewSearchById(){
        System.out.println("ENTER AN ID TO SEARCH");
    }

    public void viewLeadBook(){
        System.out.println("Which book would you like to borrow?");
    }

    public void viewReturnBook(){
        System.out.println("Enter the ID of the book you wish to return.");
    }
}
