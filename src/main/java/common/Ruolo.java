package common;

/**
 * L'enumeratore {@code Ruolo} descrive i vari tipi di utente disponibili.
 * <p>Questi sono:</p>
 * <ul>
 *     <li>Giocatore ({@code Giocatore}), ha identificatore {@code 1} nel database.</li>
 *     <li>Amministratore del locale ({@code AmministratoreLocale}), ha identificatore {@code 2} nel database.</li>
 *     <li>Amministratore della piattaforma ({@code AmministratorePiattaforma}), ha identificatore {@code 3} nel database.</li>
 * </ul>
 * @author Lorenzo Atzori
 */
public enum Ruolo {
    Giocatore, AmministratoreLocale, AmministratorePiattaforma
}
