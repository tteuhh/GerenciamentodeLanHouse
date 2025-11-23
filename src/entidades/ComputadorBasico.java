package entidades;
import serviços.ServicoInternet;

public class ComputadorBasico extends Computador implements ServicoInternet {
    private boolean internetAtiva;
    private int tempoUsoInternet;
    
    public ComputadorBasico(String numero, String processador, int memoriaRAM) {
        super(numero, processador, memoriaRAM);
        this.internetAtiva = false;
        this.tempoUsoInternet = 0;
    }
    
    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Computador Básico " + getNumero() + " ligado!");
    }
    
    @Override
    public void desligar() {
        setLigado(false);
        System.out.println("Computador Básico " + getNumero() + " desligado!");
    }
    
    @Override
    public double calcularPrecoUso(int minutos) {
        return minutos * 0.08; 
    }
    
    
    @Override
    public void conectarInternet() {
        if (isLigado()) {
            internetAtiva = true;
            System.out.println("Internet básica conectada no computador " + getNumero());
        }
    }
    
    @Override
    public void desconectarInternet() {
        internetAtiva = false;
        System.out.println("Internet básica desconectada no computador " + getNumero());
    }
    
    @Override
    public double calcularUsoInternet() {
        return tempoUsoInternet * 0.02; 
    }
    
    
    public void usarInternet(int minutos) {
        this.tempoUsoInternet += minutos;
    }
    
    public void usarInternet(int minutos, String site) {
        this.tempoUsoInternet += minutos;
        System.out.println("Navegando no site " + site + " por " + minutos + " minutos");
    }
    
    
    public boolean isInternetAtiva() { return internetAtiva; }
    public int getTempoUsoInternet() { return tempoUsoInternet; }
    
}
