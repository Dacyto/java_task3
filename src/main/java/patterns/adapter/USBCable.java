package patterns.adapter;

public class USBCable implements USB {
    @Override
    public void connectWithUSB() {
        System.out.println("Подключение через USB");
    }
}
