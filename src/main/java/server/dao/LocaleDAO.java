package server.dao;

import common.pojo.Locale;
import common.pojo.Utente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * La classe {@code LocaleDAO} funge da Data Access Object per la classe {@link Locale}.
 * @author Lorenzo Atzori
 */
public class LocaleDAO {
    private Connection conn;

    public LocaleDAO(Connection conn) {
        this.conn = conn;
    }
    public int putLocale (Locale locale) {
        String query = "INSERT INTO Locale VALUES (?, ?, ?, ?)";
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
}
