package library.java.service;

import java.util.*;
import library.java.model.ItemLibrary;

public class Repository<T extends ItemLibrary >{

    private final List<T> itens;

    public Repository(){
        this.itens = new ArrayList<>();
    }

    public void listItem(){
        for (T t : itens) {
            System.out.println(t);
        }
    }

    public void searchById(int id){
        for (T t : itens) {
            if (id == t.getId()) {
                System.out.println("FOUND!");
                System.out.println(t);
            }
        }
    }

    public ItemLibrary returnItem(int id){
        for (T t : itens) {
            if (id == t.getId()) {
                System.out.println("FOUD! Borrowed book");
                return t;
            }
            break;
        }
        System.out.println("NOT FOUND!");
        return null;
    }

    public void addItem(T item){
        System.out.println("Item add!");
        itens.add(item);
    }

}
