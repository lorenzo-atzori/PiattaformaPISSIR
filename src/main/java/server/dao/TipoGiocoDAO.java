package server.dao;

import common.pojo.Locale;
import common.pojo.TipoGioco;

import java.sql.*;
import java.util.ArrayList;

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

    /**
     * Permette di ottenere tutte le istanze di {@link TipoGioco} nel database.
     * @return {@link ArrayList} di {@link TipoGioco}.
     */
    public ArrayList<TipoGioco> getTipiGioco(){
        ArrayList<TipoGioco> giochi = new ArrayList<>();
        String query = "SELECT * FROM TipoGioco";

        try(Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {
                TipoGioco g = new TipoGioco(
                        rs.getInt("id_gioco"),
                        rs.getString("nome"),
                        rs.getString("regole")
                );
                giochi.add(g);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return giochi;
    }
}
