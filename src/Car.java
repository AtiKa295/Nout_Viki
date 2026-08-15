public class Car {
    String brand;
    String model;
    int year;
    int mileage;
    boolean isFixed;



    public Car (String brand, String model, int year, int mileage,
     boolean isFixed) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.isFixed = isFixed;
    }

    public void repair() {
        this.isFixed = true;
    }

//    public void printInfo(){
//        String status = isFixed ? "Отремонтирована" : "В ремонте";
//        System.out.println(brand + " " + model +
//                " (" + year + " г., " + mileage + " км) — Статус: " + status);
//    }


    @Override
    public String toString() {
        return "Автомобиль: " +
                "Марка: '" + brand + '\'' +
                ", Модель: '" + model + '\'' +
                ", Год выпуска: " + year +
                ", Пробег: " + mileage +
                ", Исправность: " + isFixed +
                ' ';
    }
}
