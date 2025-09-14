package repository;

import java.util.List;        // Импортируем List для хранения коллекции машин
import model.Car;             // Импортируем класс Car

// Интерфейс для работы с коллекцией автомобилей
public interface CarsRepository {
    // Метод для получения всех машин
    List<Car> getAllCars();

    // Метод для добавления нового автомобиля
    void addCar(Car car);
}