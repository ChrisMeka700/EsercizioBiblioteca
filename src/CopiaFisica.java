public class CopiaFisica {
    private String codiceInventario;
    private String statoConservazione;
    private Libro libro;

    public CopiaFisica(String codiceInventario, String statoConservazione, Libro libro) {
        this.codiceInventario = codiceInventario;
        this.statoConservazione = statoConservazione;
        this.libro = libro;
    }

    public Libro getLibro() {
        return libro;
    }

    public String getCodiceInventario() {
        return codiceInventario;
    }
}

