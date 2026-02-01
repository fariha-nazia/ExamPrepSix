public class Car {
    private String model;
    private String color;
    private double price;

    Car(String model, String color, double price){
        this.model = model;
        this.color = color;
        this.price = price;
    }

    String getModel(){
        return this.model;
    }

    String getColor(){
        return this.color;
    }

    double getPrice(){
        return this.price;
    }

    void setColor(String color){
        this.color = color;
    }

    void setPrice(double price){
        this.price = price;
    }

}
