package entidades;
import serviços.ServicoInternet;

    public class ComputadorGamer extends Computador implements ServicoInternet {
    private String placaVideo;
    private boolean internetAtiva;
    private int tempoUsoInternet;
    
    public ComputadorGamer(String numero, String processador, int memoriaRAM, String placaVideo) {
        super(numero, processador, memoriaRAM);
        this.placaVideo = placaVideo;
        this.internetAtiva = false;
        this.tempoUsoInternet = 0;
    }
    
    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Computador Gamer " + getNumero() + " ligado!");
    }
    
    @Override
    public void desligar() {
        setLigado(false);
        System.out.println("Computador Gamer " + getNumero() + " desligado!");
    }
    
    @Override
    public double calcularPrecoUso(int minutos) {
        return minutos * 0.15;
    }
    
    @Override
    public void conectarInternet() {
        if (isLigado()) {
            internetAtiva = true;
            System.out.println("Internet conectada no computador " + getNumero());
        }
    }
    
    @Override
    public void desconectarInternet() {
        internetAtiva = false;
        System.out.println("Internet desconectada no computador " + getNumero());
    }
    
    @Override
    public double calcularUsoInternet() {
        return tempoUsoInternet * 0.05;
    }
    
    public void usarInternet(int minutos) {
        this.tempoUsoInternet += minutos;
    }
    
    public void usarInternet(int minutos, String jogo) {
        this.tempoUsoInternet += minutos;
        System.out.println("Jogando " + jogo + " por " + minutos + " minutos");
    }
    
    public String getPlacaVideo() { return placaVideo; }
    public boolean isInternetAtiva() { return internetAtiva; }
    public int getTempoUsoInternet() { return tempoUsoInternet; }
}
