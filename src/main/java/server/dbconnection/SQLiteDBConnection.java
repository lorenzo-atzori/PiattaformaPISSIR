package server.dbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * La classe {@link SQLiteDBConnection} permette di creare e gestire la connessione al database.
 * @author Lorenzo Atzori
 */
public class SQLiteDBConnection {

    private static SQLiteDBConnection instance;
    private Connection connection;

    private static String dbDriver = "org.sqlite.JDBC";

    private static final String dbPath = System.getProperty("user.dir") + "\\server\\connectedGamesDB.db";
    private static String defaultDbURL = "jdbc:sqlite:" + dbPath;

    /**
     * Costruttore privato per l'unica istanza {@link SQLiteDBConnection} della classe.
     * <p>
     *     Carica il driver JDBC, apre la connessione verso il database indicato e attiva
     *     il controllo delle chiavi esterne tramite {@code PRAGMA foreign_keys = ON;}.
     *     In caso di errore registra lo stack trace senza lanciare eccezioni.
     * </p>
     * @param dbURL URL della base di dati sulla quale aprire la connessione.
     * @author Lorenzo Atzori
     */
    private SQLiteDBConnection(String dbURL) {
        try {
            Class.forName(dbDriver);
            this.connection = DriverManager.getConnection(dbURL);

            if (this.connection != null) {
                try (java.sql.Statement stmt = this.connection.createStatement()) {
                    stmt.execute("PRAGMA foreign_keys = ON;");
                    System.out.println("Foreign Keys attivate con successo.");
                }
            }

            System.out.println("Connessione stabilita: " + dbURL);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Chiude la connessione {@link Connection} senza cancellare l'istanza {@link SQLiteDBConnection}.
     * @author Lorenzo Atzori
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Connessione chiusa");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Restituisce l'istanza {@link SQLiteDBConnection}; se non esiste, viene creata e restituita.
     * @author Lorenzo Atzori
     */
    public static SQLiteDBConnection getInstance() {
        if (instance == null) {
            instance = new SQLiteDBConnection(defaultDbURL);
        }
        return instance;
    }

    /**
     * Restituisce la connessione {@link Connection} se attiva, {@code null} se chiusa.
     * @author Lorenzo Atzori
     */
    public Connection getConnection() {
        return connection;
    }


    /**
     * Utility per i test: permette di creare un'istanza con URL diverso.
     * <br>Da usare SOLO per i test, in combinazione con resetInstance().
     * @param customURL URL relativo alla cartella di progetto, esempio: "\\src\\test\\...\\esempio.db"
     * @author Lorenzo Atzori
     */
    public static SQLiteDBConnection getInstance(String customURL) {
        if (instance == null) {
            instance = new SQLiteDBConnection("jdbc:sqlite:" + System.getProperty("user.dir") + customURL);
        }
        return instance;
    }

    /**
     * Utility per i test: permette di rimuovere l'istanza.
     * <br>Da usare SOLO per i test, in combinazione con getInstance(String).
     * @author Lorenzo Atzori
     */
    public static void resetInstance() {
        if (instance != null) {
            instance.closeConnection();
            instance = null;
        }
    }
}
