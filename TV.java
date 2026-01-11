class TV implements Player {
    private boolean ligada = false;
    private int volume = 50;
    
    public void play() { 
        ligada = true; System.out.println("TV ligada"); 
    }

    public void pause() {
        System.out.println("TV em standby"); 
    }

    public void aumentarVolume() { 
        volume = Math.min(100, volume + 10); System.out.println("TV Volume: " + volume); 
    }

    public void diminuirVolume() { 
        volume = Math.max(0, volume - 10); System.out.println("TV Volume: " + volume); 
    }
    
    public String getStatus() { 
        return "TV - Volume: " + volume + " - " + (ligada ? "Ligada" : "Desligada"); 
    }
}
