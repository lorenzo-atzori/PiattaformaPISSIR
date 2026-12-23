package server.test;

import common.Ruolo;
import common.pojo.Locale;
import common.pojo.PostazioneGioco;
import common.pojo.TipoGioco;
import common.pojo.Utente;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.dao.LocaleDAO;
import server.dao.PostazioneGiocoDAO;
import server.dao.TipoGiocoDAO;
import server.dao.UtenteDAO;
import server.dbconnection.SQLiteDBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe di test per {@link PostazioneGiocoDAO}.
 * @author Atzori Lorenzo
 */
public class PostazioneGiocoTest {
    Connection conn;
    TipoGiocoDAO tipoGiocoDAO;
    PostazioneGiocoDAO postazioneGiocoDAO;
    UtenteDAO utenteDAO;
    LocaleDAO localeDAO;
    String testDbPath = "\\src\\main\\java\\server\\test\\connectedGamesPlatformDBtest.db";

    @BeforeEach
    void setUp() {
        SQLiteDBConnection.resetInstance();
        conn = SQLiteDBConnection.getInstance(testDbPath).getConnection();
        tipoGiocoDAO = new TipoGiocoDAO(conn);
        postazioneGiocoDAO = new PostazioneGiocoDAO(conn);
        utenteDAO = new UtenteDAO(conn);
        localeDAO = new LocaleDAO(conn);
    }

    @AfterEach
    void tearDown() {
        try (Statement st = conn.createStatement()) {
            st.execute("DELETE FROM Utente");
            st.execute ("DELETE FROM Locale");
            st.execute ("DELETE FROM TipoGioco");
            st.execute ("DELETE FROM PostazioneGioco");
            st.execute("DELETE FROM sqlite_sequence");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Funzione di test per {@code putPostazioneGioco(PostazioneGioco pg)}.
     * @author Lorenzo Atzori
     */
    @Test
    void putPostazioneGiocoTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.AmministratoreLocale);
        utenteDAO.putUtente(u1);
        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        localeDAO.putLocale(l1);
        TipoGioco tg1 = new TipoGioco("Freccette", "Tirare freccette ad un tabellone.");
        tipoGiocoDAO.putTipoGioco(tg1);

        PostazioneGioco pg1 = new PostazioneGioco(1,1);
        PostazioneGioco pg2 = new PostazioneGioco(1,1);
        assertEquals(1, postazioneGiocoDAO.putPostazioneGioco(pg1));
        assertEquals(2, postazioneGiocoDAO.putPostazioneGioco(pg2));
    }

    /**
     * Funzione di test per {@code getPostazioniGiocoByLocale(int id_locale)}.
     * @author Lorenzo Atzori
     */
    @Test
    void getPostazioniGiocoByLocaleTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.AmministratoreLocale);
        utenteDAO.putUtente(u1);
        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        localeDAO.putLocale(l1);
        TipoGioco tg1 = new TipoGioco("Freccette", "Tirare freccette ad un tabellone.");
        tipoGiocoDAO.putTipoGioco(tg1);

        PostazioneGioco pg1 = new PostazioneGioco(1,1);
        PostazioneGioco pg2 = new PostazioneGioco(1,1);
        postazioneGiocoDAO.putPostazioneGioco(pg1);
        postazioneGiocoDAO.putPostazioneGioco(pg2);

        assertEquals(2, postazioneGiocoDAO.getPostazioniGiocobyLocale(1).size());
        assertEquals(0, postazioneGiocoDAO.getPostazioniGiocobyLocale(2).size());
    }

    /**
     * Funzione di test per {@code deletePostazioniGioco(int id_postazione)}.
     * @author Lorenzo Atzori
     */
    @Test
    void deletePostazioniGiocoTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.AmministratoreLocale);
        utenteDAO.putUtente(u1);
        Locale l1 = new Locale ("Bar Lorenzo", "Domodossola", "Via dei Giochi, 22",1);
        localeDAO.putLocale(l1);
        TipoGioco tg1 = new TipoGioco("Freccette", "Tirare freccette ad un tabellone.");
        tipoGiocoDAO.putTipoGioco(tg1);

        PostazioneGioco pg1 = new PostazioneGioco(1,1);
        PostazioneGioco pg2 = new PostazioneGioco(1,1);
        postazioneGiocoDAO.putPostazioneGioco(pg1);
        postazioneGiocoDAO.putPostazioneGioco(pg2);

        assertTrue(postazioneGiocoDAO.deletePostazioneGioco(1));
        assertEquals(1, postazioneGiocoDAO.getPostazioniGiocobyLocale(1).size());

        assertFalse(postazioneGiocoDAO.deletePostazioneGioco(1));

        assertTrue(postazioneGiocoDAO.deletePostazioneGioco(2));
        assertEquals(0, postazioneGiocoDAO.getPostazioniGiocobyLocale(1).size());
    }
}
