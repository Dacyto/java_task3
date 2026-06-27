package patterns.adapter;

public class USBToTypeCAdapter implements  TypeC {
    private USB usb;

    public USBToTypeCAdapter(USB usb) {
        this.usb = usb;
    }

    @Override
    public void connectWithTypeC() {
        System.out.println("USB -> Type-C: ");
        usb.connectWithUSB();
    }
}
