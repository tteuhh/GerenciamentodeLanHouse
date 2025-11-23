package entidades;

    public abstract class Computador {
    private String numero;
    private String processador;
    private int memoriaRAM;
    private boolean ligado;
    
    public Computador(String numero, String processador, int memoriaRAM) {
        this.numero = numero;
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.ligado = false;
    }
    
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    
    public String getProcessador() { return processador; }
    public void setProcessador(String processador) { this.processador = processador; }
    
    public int getMemoriaRAM() { return memoriaRAM; }
    public void setMemoriaRAM(int memoriaRAM) { this.memoriaRAM = memoriaRAM; }
    
    public boolean isLigado() { return ligado; }
    public void setLigado(boolean ligado) { this.ligado = ligado; }
    
    public abstract void ligar();
    public abstract void desligar();
    public abstract double calcularPrecoUso(int minutos);
    
    public void mostrarConfiguracoes() {
        System.out.println("Computador " + numero + " - Processador: " + processador + " - RAM: " + memoriaRAM + "GB");
    }
}
