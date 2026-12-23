package server.dao;

import common.pojo.Locale;
import common.pojo.PostazioneGioco;
import common.pojo.TipoGioco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * La classe {@code PostazioneGiocoDAO} funge da Data Access Object per la classe {@link PostazioneGioco}.
 * @author Lorenzo Atzori
 */
public class PostazioneGiocoDAO {
    private Connection conn;

    public PostazioneGiocoDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Permette l'inserimento di una {@link PostazioneGioco} all'interno del database.
     * @param pg {@link PostazioneGioco} da inserire.
     * @return Identificatore della {@link PostazioneGioco} se l'operazione va a buon fine, {@code -1} altrimenti.
     */
    public int putPostazioneGioco (PostazioneGioco pg) {
        String query = "INSERT INTO PostazioneGioco (id_locale, id_gioco) VALUES (?, ?)";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, pg.getId_locale());
            st.setInt(2, pg.getId_locale());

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
