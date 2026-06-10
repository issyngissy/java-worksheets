public class Vehicle {
    
    private String driverName, licensePlate;
    private Cargo cargo;

    public Vehicle(String driverName, String licensePlate, Cargo cargo) {
        this.driverName = driverName;
        this.licensePlate = licensePlate;
        this.cargo = cargo;
    }

    public Vehicle() {
        driverName = "";
        licensePlate = "";
        cargo = new Cargo();
    }

    public Vehicle(Vehicle other) {
        this.driverName = other.driverName;
        this.licensePlate = other.licensePlate;
        this.cargo = other.cargo;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public Cargo getCargo(){
        return cargo;
    }
// vehicle1.equals(vehicle2);
    public boolean equals(Vehicle other) {
        return (this.licensePlate == other.licensePlate); 
    }

    public String toString() {
        return (" driver name: " + driverName + " license plate: " + licensePlate + " cargo: " + cargo);

    }
}
