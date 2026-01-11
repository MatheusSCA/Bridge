public class Main {
    public static void main(String[] args) {
        System.out.println("PADRAO BRIDGE\n");
        
        Player tv = new TV();
        Player yt = new YoutubePlayer("Design Patterns");
        
        ControleBasico c1 = new ControleBasico(tv);
        ControleSmart c2 = new ControleSmart(yt);
        
        System.out.println("\nUsando Controle C1\n");

        c1.ligar();
        c1.ajustarVolume(1);
        c1.status();

        System.out.println("\nTrocando de Controle (C1->C2)\n");

        c2.ligar();
        c2.modoCinema();
        c2.status();
        
    }
}