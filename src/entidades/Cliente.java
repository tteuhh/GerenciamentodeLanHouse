package entidades;

public class Cliente {
    private String nome;
    private String cpf;
    private Computador computadorAlugado;
    
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.computadorAlugado = null;
    }
    
    public void alugarComputador(Computador computador) {
        this.computadorAlugado = computador;
        System.out.println(nome + " alugou o computador " + computador.getNumero());
    }
    
    public void devolverComputador() {
        if (computadorAlugado != null) {
            System.out.println(nome + " devolveu o computador " + computadorAlugado.getNumero());
            computadorAlugado = null;
        }
    }
    
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public Computador getComputadorAlugado() { return computadorAlugado; }
    
}
