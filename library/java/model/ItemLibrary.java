package library.java.model;

abstract public class ItemLibrary{
    private static int increment = 1;
    private final int id;
    private String title;
    private boolean available;

    public ItemLibrary(String title, boolean available){
        this.id  = increment ++;
        this.title = title;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public boolean getAvailable(){
        return available;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }

    @Override
    public String toString() {
        return "{ "+
        "ID: " + this.id + "\n"+
        "TITLE: " + this.title +
        " || AVAILABLE: " + this.available +
        " }\n";
    }
    
}