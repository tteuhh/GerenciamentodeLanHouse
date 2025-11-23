package entidades;

import java.util.ArrayList;
import java.util.List;

public class LanHouse {
    private List<Computador> computadores;
    private List<Cliente> clientes;
    private double faturamentoTotal;
    
    public LanHouse() {
        this.computadores = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.faturamentoTotal = 0.0;
    }
    
    public void adicionarComputador(Computador computador) {
        computadores.add(computador);
        System.out.println("Computador " + computador.getNumero() + " adicionado à lan house");
    }
    
    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente " + cliente.getNome() + " cadastrado");
    }
    
    public void listarComputadores() {
        System.out.println("Computadores Disponíveis: ");
        for (Computador comp : computadores) {
            comp.mostrarConfiguracoes();
            if (comp instanceof ComputadorGamer) {
                System.out.println("  Tipo: Gamer - Placa de Vídeo: " + 
                                 ((ComputadorGamer) comp).getPlacaVideo());
            } else if (comp instanceof ComputadorBasico) {
                System.out.println("Tipo: Básico");
            }
        }
    }
    
    public void usarComputador(String numeroComputador, int minutos) {
        for (Computador comp : computadores) {
            if (comp.getNumero().equals(numeroComputador)) {
                comp.ligar();
                double preco = comp.calcularPrecoUso(minutos);
                faturamentoTotal += preco;
                System.out.println("Uso de " + minutos + " minutos - Preço: R$ " + preco);
                comp.desligar();
                return;
            }
        }
        System.out.println("Computador não encontrado!");
    }
    
    public void mostrarFaturamento() {
        System.out.println("Faturamento Total: R$ " + faturamentoTotal);
    }
    
    public List<Computador> getComputadores() { return computadores; }
    public List<Cliente> getClientes() { return clientes; }
    public double getFaturamentoTotal() { return faturamentoTotal; }
}
