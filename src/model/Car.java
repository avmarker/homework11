
package model;  // Указываем пакет - предназначение файла по папке

// Класс Car содержит описание автомобиля
public class Car {
    // Поля класса (свойства) с модификатором private - инкапсуляция данных
    private String number;   // номер автомобиля
    private String model;    // модель автомобиля
    private String color;    // цвет автомобиля
    private int mileage;     // пробег в километрах
    private long cost;       // стоимость автомобиля в рублях

    // Конструктор класса - для удобной инициализации объекта
    public Car(String number, String model, String color, int mileage, long cost) {
        this.number = number;     // присваиваем номер
        this.model = model;       // присваиваем модель
        this.color = color;       // присваиваем цвет
        this.mileage = mileage;   // присваиваем пробег
        this.cost = cost;         // присваиваем стоимость
    }

    // Геттер для получения номера автомобиля
    public String getNumber() { return number; }
    // Сеттер для установки номера автомобиля
    public void setNumber(String number) { this.number = number; }

    // Геттер для модели
    public String getModel() { return model; }
    // Сеттер для модели
    public void setModel(String model) { this.model = model; }

    // Геттер для цвета
    public String getColor() { return color; }
    // Сеттер для цвета
    public void setColor(String color) { this.color = color; }

    // Геттер для пробега
    public int getMileage() { return mileage; }
    // Сеттер для пробега
    public void setMileage(int mileage) { this.mileage = mileage; }

    // Геттер для стоимости
    public long getCost() { return cost; }
    // Сеттер для стоимости
    public void setCost(long cost) { this.cost = cost; }

    // Переопределенный метод toString() - возвращает описание объекта в виде строки
    @Override
    public String toString() {
        // Форматированный вывод свойств автомобиля
        return String.format("%s %s %s %d %d", number, model, color, mileage, cost);
    }
}
