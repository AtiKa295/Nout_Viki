//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Прием Автомобилей");

        Car car1 = new Car("Hyndai", "Solaris", 2018, 210_000, false);
        Car car2 = new Car("Nissan", "Tiida", 2008, 290_000, false);

        System.out.println("Машины до ремонта");
        System.out.println(car1);
        System.out.println(car2);

        System.out.println("Оформление и выполнение заказа");

        repairOrder order1 = new repairOrder(1, car1, "Замена тормозных колодок"
        , 10_000);
        repairOrder order2 = new repairOrder(2, car2, "Замена аккумулятора",
                11_400);

        System.out.println(order1);
        System.out.println(order2);


        System.out.println();
        order1.executeOrder();
        order2.executeOrder();

        System.out.println("Состояние после ремонта");
        System.out.println(car1);
        System.out.println(car2);
    }
}