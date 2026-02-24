class Filtro {
    private String campo;
    private String operador;
    private String valor;

    public Filtro(String campo, String operador, String valor) {
        this.campo = campo;
        this.operador = operador;
        this.valor = valor;
    }

    public void aplicar() {
        System.out.println("Aplicando filtro: " + campo + " " + operador + " " + valor);
    }
}