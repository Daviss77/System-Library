package library.java.controller;
import java.util.Scanner;
import library.java.model.ItemLibrary;
import library.java.service.LibraryService;
import library.java.service.Repository;
import library.java.view.Menu;

public class SystemLibrary {

    Scanner scan = new Scanner(System.in);
    Menu menu = new Menu();
    SelectionCategoryController sCategory = new SelectionCategoryController();
    Repository<ItemLibrary> r = new Repository<>();
    LibraryService serviceBook = new LibraryService();

    int option;

    public void startSystem(){
        int idSearch;
        do
        {
            menu.viewMenu();
            option = scan.nextInt();
    
            switch (option) {
                case 1 -> {
                    menu.category();   
                    int categoryLibraryOption = scan.nextInt();
                    r.addItem(sCategory.Scategory(categoryLibraryOption));
                }
                case 2 -> {
                    r.listItem();
                }
                case 3 -> {
                    menu.viewSearchById();
                    idSearch = scan.nextInt();
                    r.searchById(idSearch);
                }
                case 4 -> {
                    menu.viewLeadBook();
                    System.out.println("Enter by ID: ");
                    idSearch = scan.nextInt();
                    serviceBook.lendBook(r.returnItem(idSearch));
                }
                case 5 -> {
                    menu.viewReturnBook();
                    idSearch = scan.nextInt();
                    serviceBook.returnBook(r.returnItem(idSearch));
                }
                case 6 -> {
                    System.out.println("Exit system...");
                }
                default -> System.out.println("Option not found");
            }
    
        }while(option != 6);

    }

    
}
