public class ElectricVehicle extends Vehicle {

    String battery;
    String capability;
    boolean gas;
    String[] components;
    String vin;


    public ElectricVehicle(String battery, String capability, boolean gas, String[] components){

        this.battery = battery;
        this. capability = capability;
        this.gas = gas;
        this.components = components;

    }

    public ElectricVehicle(String battery, String capability, boolean gas, String[] components, String vin){

        this.battery = battery;
        this. capability = capability;
        this.gas = gas;
        this.components = components;
        super.vin = vin;

    }

    public ElectricVehicle(){
    }
}
