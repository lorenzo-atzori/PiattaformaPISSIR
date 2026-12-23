package common.pojo;

/**
 * La classe {@code TipoGioco} descrive i tipi di gioco registrati nella piattaforma.
 * <p>
 *     Un {@code TipoGioco} è definito da:
 *     <ul>
 *         <li>Identificatore numerico.</li>
 *         <li>Nome.</li>
 *         <li>Regole.</li>
 *     </ul>
 * </p>
 * @author Lorenzo Atzori
 */
public class TipoGioco {
    private int id_gioco;
    private String nome;
    private String regole;

    public TipoGioco(int id_gioco, String nome, String regole) {
        this.id_gioco = id_gioco;
        this.nome = nome;
        this.regole = regole;
    }

    public TipoGioco(String nome, String regole) {
        this.nome = nome;
        this.regole = regole;
    }

    public int getId_gioco() {
        return id_gioco;
    }

    public void setId_gioco(int id_gioco) {
        this.id_gioco = id_gioco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRegole() {
        return regole;
    }

    public void setRegole(String regole) {
        this.regole = regole;
    }
}
