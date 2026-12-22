package common.pojo;


import common.Ruolo;

/**
 * La classe {@code Locale} descrive i locali registrati nella piattaforma.
 * <p>
 *     Un {@code Locale} è definito da:
 *     <ul>
 *         <li>Identificatore numerico.</li>
 *         <li>Nome.</li>
 *         <li>Città.</li>
 *         <li>Indirizzo.</li>
 *         <li>Identificatore numerico del proprietario (vedi {@link Utente}).</li>
 *     </ul>
 * </p>
 * @author Lorenzo Atzori
 */
public class Locale {
    private int id_locale;
    private String nome;
    private String citta;
    private String indirizzo;
    private int id_proprietario;

    public Locale(int id_locale, String nome, String citta, String indirizzo, int id_proprietario) {
        this.id_locale = id_locale;
        this.nome = nome;
        this.citta = citta;
        this.indirizzo = indirizzo;
        this.id_proprietario = id_proprietario;
    }

    public Locale(String nome, String citta, String indirizzo, int id_proprietario) {
        this.nome = nome;
        this.citta = citta;
        this.indirizzo = indirizzo;
        this.id_proprietario = id_proprietario;
    }

    public int getId_locale() {
        return id_locale;
    }

    public void setId_locale(int id_locale) {
        this.id_locale = id_locale;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCitta() {
        return citta;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public int getId_proprietario() {
        return id_proprietario;
    }

    public void setId_proprietario(int id_proprietario) {
        this.id_proprietario = id_proprietario;
    }
}
