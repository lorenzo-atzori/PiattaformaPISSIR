package server.dao;

import common.pojo.Locale;
import common.pojo.PostazioneGioco;
import common.pojo.TipoGioco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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

    /**
     * Ottiene tutte le {@link PostazioneGioco} a partire dall'{@code id_locale}.
     * @param id_locale identificatore del {@link Locale} della {@link PostazioneGioco}.
     * @return {@link ArrayList} di {@link PostazioneGioco}.
     * @author Lorenzo Atzori
     */
    public ArrayList<PostazioneGioco> getPostazioniGiocobyLocale (int id_locale) {
        ArrayList<PostazioneGioco> postazioni = new ArrayList<>();
        String query = "SELECT * FROM PostazioneGioco WHERE id_locale = ?";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, id_locale);
            try (ResultSet rs = st.executeQuery()) {
                while(rs.next()) {
                    PostazioneGioco pg = new PostazioneGioco(
                            rs.getInt("id_postazione"),
                            rs.getInt("id_locale"),
                            rs.getInt("id_gioco")
                    );
                    postazioni.add(pg);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return postazioni;
    }

    /**
     * Permette di eliminare una {@link PostazioneGioco} inserendo il suo {@code id_postazione}.
     * @param id_postazione della {@link PostazioneGioco} da eliminare.
     * @return {@code true} se l'esito è positivo, {@code false} altrimenti.
     * @author Lorenzo Atzori
     */
    public boolean deletePostazioneGioco(int id_postazione) {
        boolean esito = true;
        String query = "DELETE FROM PostazioneGioco WHERE id_postazione = ?";

        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, id_postazione);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
