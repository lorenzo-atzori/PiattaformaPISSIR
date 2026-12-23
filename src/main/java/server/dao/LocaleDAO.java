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

    /**
     * Metodo di filtro per {@link Locale}.
     * <p>
     *     Permette di filtrare sui parametri; non è necessario inserire l'intera parola,
     *     la query ricerca utilizzando il {@code LIKE}.
     *     Per esempio, se cerchiamo un locale di Milano, è sufficiente inserire "M" per vederlo
     *     apparire nei risultati.
     * </p>
     * @param nome nome del {@link Locale}.
     * @param citta città del {@link Locale}.
     * @param indirizzo indirizzo del {@link Locale}.
     * @return {@link ArrayList} di {@link Locale} che corrispondono ai parametri.
     * @author Lorenzo Atzori
     */
    public ArrayList<Locale> filterLocali (String nome, String citta, String indirizzo) {
        ArrayList<Locale> locali = new ArrayList<>();
        String query = "SELECT * FROM Locale WHERE nome LIKE ? AND citta LIKE ? AND indirizzo LIKE ?";
        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setString(1, "%" + nome + "%");
            st.setString(2, "%" + citta + "%");
            st.setString(3, "%" + indirizzo + "%");
            try (ResultSet rs = st.executeQuery()) {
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
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return locali;
    }

    /**
     * Permette di eliminare un {@link Locale} inserendo il suo {@code id_locale}.
     * @param id_locale del {@link Locale} da eliminare.
     * @return {@code true} se l'esito è positivo, {@code false} altrimenti.
     * @author Lorenzo Atzori
     */
    public boolean deleteLocale(int id_locale) {
        boolean esito = true;
        String query = "DELETE FROM Locale WHERE id_locale = ?";

        try (PreparedStatement st = conn.prepareStatement(query)) {
            st.setInt(1, id_locale);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
