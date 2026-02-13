package library.java.service;

import library.java.model.ItemLibrary;
import library.java.model.Magazine;

public class LibraryService implements FunctionsLibrary {

    @Override
    public ItemLibrary lendBook(ItemLibrary item) {

        // regra específica
        if (item instanceof Magazine) {
            System.out.println("Revistas não podem ser emprestadas.");
            return item;
        }

        // já está emprestado
        if (!item.getAvailable()) {
            System.out.println("Item já emprestado.");
            return item;
        }

        // empresta
        item.setAvailable(false);

        System.out.println(item.getTitle() + " emprestado com sucesso.");
        return item;
    }

    @Override
    public ItemLibrary returnBook(ItemLibrary item) {

        // já disponível
        if (item.getAvailable()) {
            System.out.println("Item já está disponível.");
            return item;
        }

        // devolve
        item.setAvailable(true);

        System.out.println(item.getTitle() + " devolvido com sucesso.");
        return item;
    }
}
