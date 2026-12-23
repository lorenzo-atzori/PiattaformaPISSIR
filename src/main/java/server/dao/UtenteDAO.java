package server.dao;

import common.Ruolo;
import common.pojo.Utente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * La classe {@code UtenteDAO} funge da Data Access Object per la classe {@link Utente}.
 * @author Lorenzo Atzori
 */
public class UtenteDAO {
    private Connection conn;

    public UtenteDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Permette l'inserimento di un {@link Utente} all'interno del database.
     * @param utente {@link Utente} da inserire.
     * @return Identificatore dell'{@link Utente} se l'operazione ha successo, -1 altrimenti.
     * @author Lorenzo Atzori
     */
    public int putUtente(Utente utente) {
        String query = "INSERT INTO Utente (nome, cognome, email, password_hash, id_ruolo) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setString(1, utente.getNome());
            st.setString(2, utente.getCognome());
            st.setString(3, utente.getEmail());
            st.setString(4, utente.getPassword());
            st.setInt(5, utente.getRuoloId());

            st.executeUpdate();

            try (ResultSet generatedKeys = st.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * Permette di ottenere il valore di un {@link Ruolo} a partire dal suo identificatore.
     * <p>
     *     Seguono gli identificatori e il loro valore:
     *     <ul>
     *         <li>[1] Giocatore.</li>
     *         <li>[2] Amministratore del locale.</li>
     *         <li>[3] Amministratore della piattaforma.</li>
     *     </ul>
     * </p>
     * @param id_ruolo identificatore del {@link Ruolo} di interesse.
     * @return {@link Ruolo} di interesse.
     * @author Lorenzo Atzori
     */
    private Ruolo getRuoloFromID (int id_ruolo) {
        if (id_ruolo == 1) return Ruolo.Giocatore;
        else if (id_ruolo == 2) return Ruolo.AmministratoreLocale;
        else return Ruolo.AmministratorePiattaforma;
    }

    /**
     * Permette di ottenere un {@link Utente} a partire dalla sua {@code email} e {@code password_hash}.
     * @param email dell'{@link Utente}.
     * @param password_hash dell'{@link Utente}.
     * @return {@link Utente} se viene trovato, {@code null} altrimenti
     * @author Atzori Lorenzo.
     */
    public Utente getUtente (String email, String password_hash) {
        Utente u = null;
        String query = "SELECT id_utente, nome, cognome, email, id_ruolo FROM Utente WHERE email = ? AND password_hash = ?";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setString(1, email);
            st.setString(2, password_hash);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    u = new Utente(
                            rs.getInt("id_utente"),
                            rs.getString("nome"),
                            rs.getString("cognome"),
                            "",
                            rs.getString("email"),
                            getRuoloFromID(rs.getInt("id_ruolo"))
                    );
                    return u;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            u = null;
        }
        return null;
    }

    /**
     * Permette di ottenere un {@link Utente} dalla sua {@code email}.
     * @param email dell'{@link Utente} di interesse.
     * @return {@link Utente} di interesse se presente, {@code null} altrimenti.
     */
    public Utente getUtenteByEmail (String email) {
        Utente u = null;
        String query = "SELECT id_utente, nome, cognome, email, id_ruolo FROM Utente WHERE email = ?";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setString(1, email);
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next()) {
                    u = new Utente(
                            rs.getInt("id_utente"),
                            rs.getString("nome"),
                            rs.getString("cognome"),
                            "",
                            rs.getString("email"),
                            getRuoloFromID(rs.getInt("id_ruolo"))
                    );
                    return u;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            u = null;
        }
        return null;
    }

    /**
     * Permette di eliminare un {@link Utente} inserendo il suo {@code id_utente}.
     * @param id_utente dell'{@link Utente} da eliminare.
     * @return {@code true} se l'esito è positivo, {@code false} altrimenti.
     * @author Lorenzo Atzori
     */
    public boolean deleteUtente (int id_utente) {
        boolean esito = true;
        String query = "DELETE FROM Utente WHERE id_utente = ?";

        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, id_utente);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
