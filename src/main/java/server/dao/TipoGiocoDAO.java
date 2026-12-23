package server.dao;

import common.pojo.Locale;
import common.pojo.TipoGioco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * La classe {@code TipoGiocoDAO} funge da Data Access Object per la classe {@link TipoGioco}.
 * @author Lorenzo Atzori
 */
public class TipoGiocoDAO {
    private Connection conn;

    public TipoGiocoDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Permette l'inserimento di un {@link TipoGioco} all'interno del database.
     * @param gioco {@link TipoGioco} da inserire.
     * @return Identificatore del {@link TipoGioco} se l'operazione va a buon fine, {@code -1} altrimenti.
     */
    public int putTipoGioco (TipoGioco gioco) {
        String query = "INSERT INTO TipoGioco (nome, regole) VALUES (?, ?)";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setString(1, gioco.getNome());
            st.setString(2, gioco.getRegole());

            st.executeUpdate();

            try (ResultSet generatedKeys = st.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    return -1;
    }
}
