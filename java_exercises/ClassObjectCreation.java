class ClassObjectCreation{
    static class Car{
        String make;
        String model;
        String year;
        public Car(String make, String model, String year){
            this.make=make;
            this.model=model;
            this.year=year;
        }
    }
    
    public static void displayDetails(Car car){
        System.out.println("Car Make: " + car.make);
        System.out.println("Car Model: " + car.model);
        System.out.println("Car Year: " + car.year);
    }
    public static void main(String[] args){
        Car c1=new Car("Toyota","Camry","2020");
        displayDetails(c1);
    }
}
