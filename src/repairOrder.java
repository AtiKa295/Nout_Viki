public class repairOrder {
    int orderID;
    Car car;
    String workDescription;
    double basePrice;


    public repairOrder(int orderID, Car car, String workDescription, double basePrice){
        this.orderID = orderID;
        this.car = car;
        this.workDescription = workDescription;
        this.basePrice = basePrice;
    }

    public double calculatePrice () {
        if (car.year < 2005 || car.mileage > 150000) {
            return basePrice * 1.2;
        }
        return basePrice;
    }


    public void executeOrder() {
        car.repair();
        double finalPrice = calculatePrice();
        System.out.println("Заказ #" + orderID + " " +
                " (" + workDescription + ") выполнен. Сумма к оплате: " + finalPrice + " руб.");
    }


    @Override
    public String toString() {
        return "Заказ: " +
                "Номер заявки: " + orderID +
                ", машина: " + car +
                ", Работы: '" + workDescription + '\'' +
                ", Цена: " + basePrice +
                ' ';
    }
}
