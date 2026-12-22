package server.test;

import common.Ruolo;
import common.pojo.Utente;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import server.dao.UtenteDAO;
import server.dbconnection.SQLiteDBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe di test per {@link UtenteDAO}.
 * @author Atzori Lorenzo
 */
public class UtenteDAOTest {
    Connection conn;
    UtenteDAO utenteDAO;
    String testDbPath = "\\src\\main\\java\\server\\test\\connectedGamesPlatformDBtest.db";

    @BeforeEach
    void setUp() {
        SQLiteDBConnection.resetInstance();
        conn = SQLiteDBConnection.getInstance(testDbPath).getConnection();
        utenteDAO = new UtenteDAO(conn);
    }

    @AfterEach
    void tearDown() {
        try (Statement st = conn.createStatement()) {
            st.execute("DELETE FROM Utente");
            st.execute("DELETE FROM sqlite_sequence");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Test di {@code putUtente(Utente utente)}.
     * @author Atzori Lorenzo
     */
    @Test
    void putUtenteTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(1, utenteDAO.putUtente(u1));

        Utente u2 = new Utente("Nicolo", "Atzori", "Password123!", "nico@mail.com", Ruolo.AmministratoreLocale);
        assertEquals(2, utenteDAO.putUtente(u2));

        Utente u3 = new Utente("Giovanni", "Cuppone", "Password123!", "gio@mail.com", Ruolo.AmministratorePiattaforma);
        assertEquals(3, utenteDAO.putUtente(u3));

        Utente u4 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(-1, utenteDAO.putUtente(u4));
    }

    /**
     * Test di {@code getUtente (String email, String password_hash)}.
     * @author Atzori Lorenzo
     */
    @Test
    void getUtenteTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(1, utenteDAO.putUtente(u1));

        Utente u1_search = utenteDAO.getUtente("lore@mail.com", "Password123!");
        assertEquals("Lorenzo", u1_search.getNome());
        assertEquals("Atzori", u1_search.getCognome());
        assertEquals("lore@mail.com", u1_search.getEmail());
        assertEquals(Ruolo.Giocatore, u1_search.getRuolo());

        assertNull(utenteDAO.getUtente("nico@mail.com", "Password123!"));
    }

    /**
     * Test di {@code getUtenteByEmail (String email)}.
     * @author Atzori Lorenzo
     */
    @Test
    void getUtenteByEmailTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(1, utenteDAO.putUtente(u1));

        Utente u1_search = utenteDAO.getUtenteByEmail("lore@mail.com");

        assertEquals("Lorenzo", u1_search.getNome());
        assertEquals("Atzori", u1_search.getCognome());
        assertEquals("lore@mail.com", u1_search.getEmail());
        assertEquals(Ruolo.Giocatore, u1_search.getRuolo());

        assertNull(utenteDAO.getUtenteByEmail("nico@mail.com"));
    }

    /**
     * Test di {@code deleteUtente (int id_utente)}.
     * @author Atzori Lorenzo
     */
    @Test
    void deleteUtenteTest() {
        Utente u1 = new Utente("Lorenzo", "Atzori", "Password123!", "lore@mail.com", Ruolo.Giocatore);
        assertEquals(1, utenteDAO.putUtente(u1));

        Utente u1_search = utenteDAO.getUtenteByEmail("lore@mail.com");

        assertTrue(utenteDAO.deleteUtente(1));
        assertFalse(utenteDAO.deleteUtente(1));
    }
}
