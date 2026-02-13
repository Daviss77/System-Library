package library.java.controller;

import java.util.Scanner;
import library.java.model.Book;
import library.java.model.Hq;
import library.java.model.ItemLibrary;
import library.java.model.Magazine;
import library.java.view.Menu;

public class SelectionCategoryController {

    Scanner scan = new Scanner(System.in);
    Menu menu = new Menu();

    public ItemLibrary Scategory(int option){
        switch (option) {
            case 1 -> {
                scan.nextLine();
                System.out.println("Enter the book title: ");
                String name = scan.nextLine();
                return new Book(name, optionAvailable());
            }
            case 2 -> {
                System.out.println("Enter the HQ title");
                scan.nextLine();
                String name = scan.nextLine();
                return new Magazine(name, optionAvailable());
            }
            case 3 -> {
                System.out.println("Enter the Magazine title");
                scan.nextLine();
                String name = scan.nextLine();
                return new Hq(name, optionAvailable());
            }
            default -> System.out.println("Option not found!");
        }
        
        return null;
    }

    private boolean optionAvailable(){
        menu.viewAvailable();
        int option = scan.nextInt();
        return option == 1;
    }
}
