package library.java.service;

import library.java.model.ItemLibrary;

 public interface FunctionsLibrary{
    public ItemLibrary lendBook(ItemLibrary item);
    public ItemLibrary returnBook(ItemLibrary item);
    
    
}
