import entidades.Cliente;
import entidades.Computador;
import entidades.ComputadorBasico;
import entidades.ComputadorGamer;
import entidades.LanHouse;
import serviços.ServicoInternet;

public class App {
    public static void main(String[] args) {
        LanHouse lanHouse = new LanHouse();
        
        Computador gamer1 = new ComputadorGamer("G001", "Intel i7", 16, "RTX 3060");
        Computador gamer2 = new ComputadorGamer("G002", "AMD Ryzen 7", 32, "RTX 4070");
        Computador basico1 = new ComputadorBasico("B001", "Intel i3", 8);
        Computador basico2 = new ComputadorBasico("B002", "AMD Ryzen 3", 8);
        
        lanHouse.adicionarComputador(gamer1);
        lanHouse.adicionarComputador(gamer2);
        lanHouse.adicionarComputador(basico1);
        lanHouse.adicionarComputador(basico2);
        
        Cliente cliente1 = new Cliente("Gilmar Santos", "123.456.789-00");
        Cliente cliente2 = new Cliente("Nicolas Caripuna", "987.654.321-00");
        
        lanHouse.adicionarCliente(cliente1);
        lanHouse.adicionarCliente(cliente2);
        
        lanHouse.listarComputadores();
        
        System.out.println("Simulação de Uso");
        
        cliente1.alugarComputador(gamer1);
        lanHouse.usarComputador("G001", 120);
        
        cliente2.alugarComputador(basico1);
        lanHouse.usarComputador("B001", 90);
        
        System.out.println("Testando Serviço de Internet: ");
        ServicoInternet servicoGamer = (ServicoInternet) gamer1;
        servicoGamer.conectarInternet();
        
        System.out.println("Testando Sobrecarga: ");
        ComputadorGamer gamer = (ComputadorGamer) gamer1;
        gamer.usarInternet(60);
        gamer.usarInternet(30, "Counter Strike");
        
        ComputadorBasico basico = (ComputadorBasico) basico1;
        basico.usarInternet(45);
        basico.usarInternet(15, "www.google.com");
        
        lanHouse.mostrarFaturamento();
        
        cliente1.devolverComputador();
        cliente2.devolverComputador();
    }
}