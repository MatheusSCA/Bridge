class ControleSmart extends Controle {
    public ControleSmart(Player player) { super(player); }
    public void modoCinema() {
        System.out.println("Modo Cinema");
        for (int i = 0; i < 3; i++) player.aumentarVolume();
    }
    public void modoSilencioso() {
        System.out.println("Modo Silencioso");
        for (int i = 0; i < 10; i++) player.diminuirVolume();
    }
}