/**
 * SRP:
 * Representa un criterio de filtrado.
 */
public class Filtro {

    private String campo;
    private String operador;
    private String valor;

    public Filtro(String campo, String operador, String valor) {
        this.campo = campo;
        this.operador = operador;
        this.valor = valor;
    }

    public boolean validar() {
        return campo != null && operador != null && valor != null;
    }

    public String describir() {
        return campo + " " + operador + " " + valor;
    }
}