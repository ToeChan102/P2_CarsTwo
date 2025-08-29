public class Car {
    String make = "";
    String model = "";
    int year = 0;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public Car(){
        this.make = "Unk";
        this.model = "Unk";
        this.year = 0;
    }
    public String getMake(){
        return make;
    }

    public String getModel(){
        return model;
    }

    public int getYear(){
        return year;
    }

    public void setMake(String make){
        this.make = make;
    }

    public void setModel(String model){
        this.model = model;
    }

    public void setYear(int year){
        this.year = year;
    }

    public String printInfo(){
        String print = "\n";
        print += "Make: " + make + "\n";
        print += "Model: " + model + "\n";
        print += "Year: " + year + "\n";
        return print;
    }
}
