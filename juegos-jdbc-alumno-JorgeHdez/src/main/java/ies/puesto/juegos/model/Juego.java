package ies.puesto.juegos.model;

public  class Juego {
    private  long identificador;
    private  String titulo;
    private  String genero;
    private  int costeEnCentimos;
    private  int jugadoresMinimos;
    private  int jugadoresMaximos;
    private  int minutosDePartida;

    public Juego(long idFila, String nombreFila, String categoriaFila, int precioFila, int minJugadoresFila, int maxJugadoresFila, int duracionFila) {
    }


    public long getIdentificador() {
        return identificador;
    }

    public void setIdentificador(long identificador) {
        this.identificador = identificador;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getCosteEnCentimos() {
        return costeEnCentimos;
    }

    public void setCosteEnCentimos(int costeEnCentimos) {
        this.costeEnCentimos = costeEnCentimos;
    }

    public int getJugadoresMinimos() {
        return jugadoresMinimos;
    }

    public void setJugadoresMinimos(int jugadoresMinimos) {
        this.jugadoresMinimos = jugadoresMinimos;
    }

    public int getJugadoresMaximos() {
        return jugadoresMaximos;
    }

    public void setJugadoresMaximos(int jugadoresMaximos) {
        this.jugadoresMaximos = jugadoresMaximos;
    }

    public int getMinutosDePartida() {
        return minutosDePartida;
    }

    public void setMinutosDePartida(int minutosDePartida) {
        this.minutosDePartida = minutosDePartida;
    }
}
