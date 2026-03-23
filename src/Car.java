public class Car {
    String brand;
    int price;
    String colour;

    Car (String brand, String colour, int price){
        this.brand=brand;
        this.colour=colour;
        this.price=price;
    }

    void engineStarts () {
        System.out.println(this.brand + " Engine is Starting");
        System.out.println(this.brand + " Engine started");
    }

}
