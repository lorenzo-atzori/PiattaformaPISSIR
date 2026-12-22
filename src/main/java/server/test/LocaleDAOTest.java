package server.test;

import common.Ruolo;
import common.pojo.Locale;
import common.pojo.Utente;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.dao.LocaleDAO;
import server.dao.UtenteDAO;
import server.dbconnection.SQLiteDBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe di test per {@link LocaleDAO}.
 * @author Atzori Lorenzo
 */
public class LocaleDAOTest {
    Connection conn;
    LocaleDAO localeDAO;
    UtenteDAO utenteDAO;
    String testDbPath = "\\src\\main\\java\\server\\test\\connectedGamesPlatformDBtest.db";

    @BeforeEach
    void setUp() {
        SQLiteDBConnection.resetInstance();
        conn = SQLiteDBConnection.getInstance(testDbPath).getConnection();
        localeDAO = new LocaleDAO(conn);
        utenteDAO = new UtenteDAO(conn);
    }

    @AfterEach
    void tearDown() {
        try (Statement st = conn.createStatement()) {
            st.execute("DELETE FROM Utente");
            st.execute ("DELETE FROM Locale");
            st.execute("DELETE FROM sqlite_sequence");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Funzione di test per {@code putLocale(Locale locale}.
     * @author Lorenzo Atzori
     */
    @Test
    void putLocaleTest(){
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(1, utenteDAO.putUtente(u1));

        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        assertEquals(1, localeDAO.putLocale(l1));
    }

    /**
     * Funzione di test per {@code getLocali()}.
     * @author Lorenzo Atzori
     */
    @Test
    void getLocaliTest(){
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(1, utenteDAO.putUtente(u1));

        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        assertEquals(1, localeDAO.putLocale(l1));

        assertEquals(1, localeDAO.getLocali().size());

        assertTrue(utenteDAO.deleteUtente(1));
        assertEquals(0, localeDAO.getLocali().size());
    }
}
