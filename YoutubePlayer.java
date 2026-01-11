class YoutubePlayer implements Player {
    private boolean playing = false;
    private int volume = 30;
    private String videoAtual;
    
    public YoutubePlayer(String video) { 
        this.videoAtual = video; 
    }
    public void play() { 
        playing = true; System.out.println("YouTube: " + videoAtual); 
    }

    public void pause() { 
        playing = false; System.out.println("YouTube: Pausado"); 
    }
    public void aumentarVolume() { 
        volume = Math.min(100, volume + 5); System.out.println("YouTube Volume: " + volume); 
    }
    public void diminuirVolume() { 
        volume = Math.max(0, volume - 5); System.out.println("YouTube Volume: " + volume); 
    }
    public String getStatus() { 
        return "YouTube - " + videoAtual + " - Volume: " + volume; 
    }
}

abstract class Controle {
    protected Player player;
    public Controle(Player player) { this.player = player; }
    public void ligar() { player.play(); }
    public void desligar() { player.pause(); }
    public void status() { System.out.println("Status: " + player.getStatus()); }
}
