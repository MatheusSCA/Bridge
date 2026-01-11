class ControleBasico extends Controle {
    public ControleBasico(Player player) { super(player); }
    public void ajustarVolume(int nivel) {
        System.out.print("Controle Basico: ");
        if (nivel > 0) player.aumentarVolume();
        else if (nivel < 0) player.diminuirVolume();
    }
}