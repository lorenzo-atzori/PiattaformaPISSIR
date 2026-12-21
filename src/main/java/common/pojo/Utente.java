package common.pojo;

import common.Ruolo;

/**
 * La classe {@code Utente} descrive gli utilizzatori della piattaforma.
 * <p>
 *     Un {@code Utente} è definito da:
 *     <ul>
 *         <li>Identificatore numerico.</li>
 *         <li>Nome.</li>
 *         <li>Cognome.</li>
 *         <li>Email.</li>
 *         <li>Password.</li>
 *         <li>Ruolo (vedi {@link Ruolo}).</li>
 *     </ul>
 * </p>
 * @author Lorenzo Atzori
 */
public class Utente {
    private int id;
    private String nome;
    private String cognome;
    private String password;
    private String email;
    private Ruolo ruolo;

    public Utente(int id, String nome, String cognome, String password, String email, Ruolo ruolo) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.password = password;
        this.email = email;
        this.ruolo = ruolo;
    }

    public Utente(String nome, String cognome, String password, String email, Ruolo ruolo) {
        this.nome = nome;
        this.cognome = cognome;
        this.password = password;
        this.email = email;
        this.ruolo = ruolo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Ruolo getRuolo() {
        return ruolo;
    }

    public int getRuoloId () {
        if (ruolo == Ruolo.Giocatore) return 1;
        else if (ruolo == Ruolo.AmministratoreLocale) return 2;
        else return 3;
    }

    public void setRuolo(Ruolo ruolo) {
        this.ruolo = ruolo;
    }
}
