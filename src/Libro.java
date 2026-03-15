import java.util.ArrayList;

public class Libro {
    private String isbn;
    private String titolo;
    private String editore;
    private ArrayList<Autore> autori;

    public Libro(String isbn, String titolo, String editore) {
        this.isbn = isbn;
        this.titolo = titolo;
        this.editore = editore;
        autori = new ArrayList<>();
    }

    public void aggiungiAutore(Autore autore) {
        autori.add(autore);
    }

    public ArrayList<Autore> getAutori() {
        return autori;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return titolo + " - ISBN: " + isbn;
    }
}
