package BuilderPatternExample;

public class TestBuilder {
    public static void main(String[] args) {
        Computer gamingPC = new Computer.ComputerBuilder()
            .setCPU("Intel Core i9")
            .setRAM("32GB")
            .setStorage("1TB SSD")
            .setGraphicsCard(true)
            .setBluetooth(true)
            .build();
            
        Computer officePC = new Computer.ComputerBuilder()
            .setCPU("Intel Core i5")
            .setRAM("8GB")
            .setStorage("512GB SSD")
            .setGraphicsCard(false)
            .build();
            
        System.out.println(gamingPC);
        System.out.println(officePC);
    }
}
