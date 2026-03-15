import java.time.LocalDate;

public class Socio {
    private int numeroTessera;
    private String nome;
    private String cognome;
    private LocalDate dataIscrizione;

    public Socio(int numeroTessera, String nome, String cognome, LocalDate dataIscrizione) {
        this.numeroTessera = numeroTessera;
        this.nome = nome;
        this.cognome = cognome;
        this.dataIscrizione = dataIscrizione;
    }

    public int getNumeroTessera() {
        return numeroTessera;
    }
}