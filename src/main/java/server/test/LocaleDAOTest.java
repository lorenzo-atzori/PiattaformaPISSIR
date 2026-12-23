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

import static org.junit.jupiter.api.Assertions.*;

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

    /**
     * Funzione di test per {@code filterLocali (String nome, String citta, String indirizzo)}.
     * @author Lorenzo Atzori
     */
    @Test
    void filterLocaliTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.AmministratoreLocale);
        assertEquals(1, utenteDAO.putUtente(u1));

        Utente u2 = new Utente("Nicolo", "Atzori", "Password123!", "nico@mail.com", Ruolo.AmministratoreLocale);
        assertEquals(2, utenteDAO.putUtente(u2));

        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        assertEquals(1, localeDAO.putLocale(l1));

        Locale l2 = new Locale ("Bar Nicolo", "Verbania", "Via delle freccette, 37",2);
        assertEquals(2, localeDAO.putLocale(l2));

        assertEquals(2, localeDAO.filterLocali("Bar", "", "").size());
        assertEquals(1, localeDAO.filterLocali("Bar", "Do", "").size());
        assertEquals(1, localeDAO.filterLocali("Bar", "Do", "Via de").size());
        assertEquals(2, localeDAO.filterLocali("", "", "").size());
        assertEquals(0, localeDAO.filterLocali("5", "", "").size());
    }

    /**
     * Funzione di test per {@code deleteLocale(int id_locale)}.
     * @author Lorenzo Atzori
     */
    @Test
    void deleteLocaleTest(){
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.AmministratoreLocale);
        assertEquals(1, utenteDAO.putUtente(u1));

        Utente u2 = new Utente("Nicolo", "Atzori", "Password123!", "nico@mail.com", Ruolo.AmministratoreLocale);
        assertEquals(2, utenteDAO.putUtente(u2));

        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        assertEquals(1, localeDAO.putLocale(l1));

        Locale l2 = new Locale ("Bar Nicolo", "Verbania", "Via delle freccette, 37",2);
        assertEquals(2, localeDAO.putLocale(l2));

        assertTrue(localeDAO.deleteLocale(1));
        assertEquals(1, localeDAO.getLocali().size());

        assertFalse(localeDAO.deleteLocale(1));

        assertTrue(localeDAO.deleteLocale(2));
        assertEquals(0, localeDAO.getLocali().size());
    }
}
