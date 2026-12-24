package task2;

public class BalaxyFactory implements DeviceFactory {
    public Laptop createLaptop() { return new BalaxyLaptop(); }
    public Netbook createNetbook() { return new BalaxyNetbook(); }
    public EBook createEBook() { return new BalaxyEBook(); }
    public Smartphone createSmartphone() { return new BalaxySmartphone(); }
}