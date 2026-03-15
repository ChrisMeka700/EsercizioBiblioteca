//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Biblioteca b = new Biblioteca();

        Autore a1 = new Autore("Chris", "Meka", "Albanese");

        Libro l1 = new Libro("1111", "Titolo1", "Bompiani");
        l1.aggiungiAutore(a1);

        Libro l2 = new Libro("2222", "Titolo2", "Bompiani");
        l2.aggiungiAutore(a1);

        b.aggiungiLibro(l1);
        b.aggiungiLibro(l2);

        CopiaFisica c1 = new CopiaFisica("C1", "Nuovo", l1);
        CopiaFisica c2 = new CopiaFisica("C2", "Usurato", l1);

        Socio s1 = new Socio(1, "Mario", "Rossi", LocalDate.now());

        Prestito p1 = new Prestito(c1, s1, LocalDate.now());
        Prestito p2 = new Prestito(c2, s1, LocalDate.now());

        b.aggiungiPrestito(p1);
        b.aggiungiPrestito(p2);

        System.out.println("Numero libri autore: " +
                b.numeroLibriAutore("Chris", "Meka"));

        System.out.println("Lista libri autore: " +
                b.libriAutore("Chris", "Meka"));

        System.out.println("Libro più prestato: " +
                b.libroPiuPrestato());
    }
}