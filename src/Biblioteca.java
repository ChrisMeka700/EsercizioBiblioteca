import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> libri = new ArrayList<>();
    private ArrayList<Prestito> prestiti = new ArrayList<>();

    public void aggiungiLibro(Libro libro) {
        libri.add(libro);
    }

    public void aggiungiPrestito(Prestito prestito) {
        prestiti.add(prestito);
    }

    // 1 numero libri scritti da un autore
    public int numeroLibriAutore(String nome, String cognome) {

        int count = 0;

        for (Libro l : libri) {
            for (Autore a : l.getAutori()) {

                if (a.getNome().equalsIgnoreCase(nome) &&
                        a.getCognome().equalsIgnoreCase(cognome)) {

                    count++;
                    break;
                }
            }
        }

        return count;
    }

    // 2 lista libri di un autore
    public ArrayList<Libro> libriAutore(String nome, String cognome) {

        ArrayList<Libro> risultato = new ArrayList<>();

        for (Libro l : libri) {
            for (Autore a : l.getAutori()) {

                if (a.getNome().equalsIgnoreCase(nome) &&
                        a.getCognome().equalsIgnoreCase(cognome)) {

                    risultato.add(l);
                    break;
                }
            }
        }

        return risultato;
    }

    // 3 libro più prestato
    public Libro libroPiuPrestato() {

        Libro piuPrestato = null;
        int max = 0;

        for (Libro l : libri) {

            int count = 0;

            for (Prestito p : prestiti) {
                if (p.getCopia().getLibro().getIsbn().equals(l.getIsbn())) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
                piuPrestato = l;
            }
        }

        return piuPrestato;
    }
}
