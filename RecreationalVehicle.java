public class RecreationalVehicle {
    private int serialNumber;
    private String name;
    private String model;
    private int year;
    private String manufacturer;
    private float baseCost;
    // From association
    private Invoice invoice;

    public RecreationalVehicle(int serial, String name, String model, int year, String manufacturer, float basecost) {
        this.serialNumber = serial;
        this.name = name;
        this.model = model;
        this.year = year;
        this.manufacturer = manufacturer;
        this.baseCost = basecost;
    }

    public String toString() {
        return "RecreationalVehicle:" +
                "\nSerial Number = " + serialNumber +
                "\nName = " + name +
                "\nModel = " + model +
                "\nYear = " + year +
                "\nManufacturer = " + manufacturer +
                "\nBase Cost = " + baseCost;
    }
}