package Interface;

public class TermostatoSmart implements DispositivoLigavel, SensorTemperatura{
    private boolean ligado = false;
    @Override
    public void ligar() {
        this.ligado = true;
        System.out.println("Termostato ligado");
    }
    @Override
    public void desligar() {
        this.ligado = false;
        System.out.println("Termostato desligado");
    }

    @Override
    public double lerTemperatura() {
        return 22.5; // simulação de leitura
    }
}
