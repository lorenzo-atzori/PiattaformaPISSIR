package server.test;

import common.pojo.TipoGioco;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.dao.TipoGiocoDAO;
import server.dbconnection.SQLiteDBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Classe di test per {@link TipoGiocoDAO}.
 * @author Atzori Lorenzo
 */
public class TipoGiocoTest {
    Connection conn;
    TipoGiocoDAO tipoGiocoDAO;
    String testDbPath = "\\src\\main\\java\\server\\test\\connectedGamesPlatformDBtest.db";

    @BeforeEach
    void setUp() {
        SQLiteDBConnection.resetInstance();
        conn = SQLiteDBConnection.getInstance(testDbPath).getConnection();
        tipoGiocoDAO = new TipoGiocoDAO(conn);
    }

    @AfterEach
    void tearDown() {
        try (Statement st = conn.createStatement()) {
            st.execute("DELETE FROM Utente");
            st.execute ("DELETE FROM Locale");
            st.execute ("DELETE FROM TipoGioco");
            st.execute("DELETE FROM sqlite_sequence");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Funzione di test per {@code putTipoGioco(TipoGioco gioco)}.
     * @author Lorenzo Atzori
     */
    @Test
    void putTipoGiocoTest(){
        TipoGioco tg1 = new TipoGioco("Freccette", "Tirare freccette ad un tabellone.");
        assertEquals(1, tipoGiocoDAO.putTipoGioco(tg1));

        TipoGioco tg2 = new TipoGioco("Air-hockey", "Tirare un dischetto su un tavolo.");
        assertEquals(2, tipoGiocoDAO.putTipoGioco(tg2));
        assertEquals(-1, tipoGiocoDAO.putTipoGioco(tg2));
    }

    /**
     * Funzione di test per {@code getTipiGioco()}.
     * @author Lorenzo Atzori
     */
    @Test
    void getTipiGiocoTest(){
        TipoGioco tg1 = new TipoGioco("Freccette", "Tirare freccette ad un tabellone.");
        tipoGiocoDAO.putTipoGioco(tg1);
        assertEquals(1, tipoGiocoDAO.getTipiGioco().size());

        TipoGioco tg2 = new TipoGioco("Air-hockey", "Tirare un dischetto su un tavolo.");
        tipoGiocoDAO.putTipoGioco(tg2);
        assertEquals(2, tipoGiocoDAO.getTipiGioco().size());
    }
}
