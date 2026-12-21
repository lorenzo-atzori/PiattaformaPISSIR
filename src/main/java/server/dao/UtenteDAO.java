package server.dao;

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
    public int inserisciUtente(Utente utente) {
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
    
}
