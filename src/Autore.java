public class Autore {
    private String nome;
    private String cognome;
    private String nazionalita;

    public Autore(String nome, String cognome, String nazionalita) {
        this.nome = nome;
        this.cognome = cognome;
        this.nazionalita = nazionalita;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    @Override
    public String toString() {
        return nome + " " + cognome + " (" + nazionalita + ")";
    }
}