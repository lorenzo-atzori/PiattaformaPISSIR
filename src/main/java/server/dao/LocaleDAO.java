package server.dao;

import common.pojo.Locale;
import common.pojo.Utente;

import java.sql.*;
import java.util.ArrayList;

/**
 * La classe {@code LocaleDAO} funge da Data Access Object per la classe {@link Locale}.
 * @author Lorenzo Atzori
 */
public class LocaleDAO {
    private Connection conn;

    public LocaleDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Permette l'inserimento di un {@link Locale} all'interno del database.
     * @param locale {@link Locale} da inserire.
     * @return Identificatore del {@link Locale} se l'operazione va a buon fine, {@code -1} altrimenti.
     */
    public int putLocale (Locale locale) {
        String query = "INSERT INTO Locale (nome, citta, indirizzo, id_proprietario) VALUES (?, ?, ?, ?)";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setString(1, locale.getNome());
            st.setString(2, locale.getCitta());
            st.setString(3, locale.getIndirizzo());
            st.setInt(4, locale.getId_proprietario());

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
     * Permette di ottenere tutte le istanze di {@link Locale} nel database.
     * @return {@link ArrayList} di {@link Locale}.
     */
    public ArrayList<Locale> getLocali(){
        ArrayList<Locale> locali = new ArrayList<>();
        String query = "SELECT * FROM Locale";

        try(Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {
                Locale l = new Locale(
                        rs.getInt("id_locale"),
                        rs.getString("nome"),
                        rs.getString("citta"),
                        rs.getString("indirizzo"),
                        rs.getInt("id_proprietario")
                );
                locali.add(l);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return locali;
    }
}
