package common.pojo;

/**
 * La classe {@code PostazioneGioco} descrive le postazioni di gioco registrate nella piattaforma.
 * <p>
 *     Una {@code PostazioneGioco} è definito da:
 *     <ul>
 *         <li>Identificatore numerico.</li>
 *         <li>Identificazione numerica del {@link Locale}.</li>
 *         <li>Identificazione numerica del {@link TipoGioco}.</li>
 *     </ul>
 * </p>
 * @author Lorenzo Atzori
 */
public class PostazioneGioco {
    private int id_postazione;
    private int id_locale;
    private int id_gioco;

    public PostazioneGioco(int id_postazione, int id_locale, int id_gioco) {
        this.id_postazione = id_postazione;
        this.id_locale = id_locale;
        this.id_gioco = id_gioco;
    }

    public PostazioneGioco(int id_locale, int id_gioco) {
        this.id_locale = id_locale;
        this.id_gioco = id_gioco;
    }

    public int getId_postazione() {
        return id_postazione;
    }

    public void setId_postazione(int id_postazione) {
        this.id_postazione = id_postazione;
    }

    public int getId_locale() {
        return id_locale;
    }

    public void setId_locale(int id_locale) {
        this.id_locale = id_locale;
    }

    public int getId_gioco() {
        return id_gioco;
    }

    public void setId_gioco(int id_gioco) {
        this.id_gioco = id_gioco;
    }
}
