import java.time.LocalDate;

public class Prestito {
    private CopiaFisica copia;
    private Socio socio;
    private LocalDate dataInizio;
    private LocalDate dataScadenza;
    private LocalDate dataRestituzione;

    public Prestito(CopiaFisica copia, Socio socio, LocalDate dataInizio) {
        this.copia = copia;
        this.socio = socio;
        this.dataInizio = dataInizio;
        this.dataScadenza = dataInizio.plusDays(30);
    }

    public void restituzione(LocalDate data) {
        this.dataRestituzione = data;
    }

    public CopiaFisica getCopia() {
        return copia;
    }
}