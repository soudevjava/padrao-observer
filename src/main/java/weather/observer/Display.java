package weather.observer;

public class Display implements Observer {
    private String nomeDisplay;

    public Display(String nomeDisplay) {
        this.nomeDisplay = nomeDisplay;
    }

    @Override
    public void update(float temperatura) {
        System.out.println(nomeDisplay + " recebeu atualização: Temperatura = " + temperatura + "°C");
    }
}
