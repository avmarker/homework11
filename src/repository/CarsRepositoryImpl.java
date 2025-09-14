package repository;

import java.util.ArrayList;   // Реализация использует ArrayList
import java.util.List;        // Коллекция List
import java.io.*;             // Для работы с файлами

import model.Car;             // Импортируем класс Car

// Реализация интерфейса CarsRepository
public class CarsRepositoryImpl implements CarsRepository {
    // Внутренний список для хранения машин
    private List<Car> cars = new ArrayList<>();

    // Метод для добавления автомобиля в список
    @Override
    public void addCar(Car car) {
        cars.add(car);
    }

    // Метод для получения всех автомобилей
    @Override
    public List<Car> getAllCars() {
        return cars;
    }

    // Метод для чтения данных из файла
    public void loadFromFile(String filename) {
        // Используем try-with-resources для автоматического закрытия
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;  // Переменная для чтения строки
            // Пока есть строки для чтения
            while ((line = br.readLine()) != null) {
                // Каждый автомобиль в файле разделен символом '|'
                String[] parts = line.split("\\|");
                if (parts.length == 5) { // Проверка на правильность формата
                    String number = parts[0].trim();   // Номер
                    String model = parts[1].trim();    // Модель
                    String color = parts[2].trim();    // Цвет
                    int mileage = Integer.parseInt(parts[3].trim()); // Пробег
                    long cost = Long.parseLong(parts[4].trim());      // Стоимость
                    // Создаем объект Car и добавляем в список
                    addCar(new Car(number, model, color, mileage, cost));
                }
            }
        } catch (IOException e) {
            // Обработка ошибок чтения файла
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }

    // Метод для записи данных в файл
    public void saveToFile(String filename) {
        // Используем try-with-resources
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            // Для каждого автомобиля в списке
            for (Car c : cars) {
                // Форматируем строку для файла
                String line = String.format("%s|%s|%s|%d|%d",
                        c.getNumber(), c.getModel(), c.getColor(), c.getMileage(), c.getCost());
                // Записываем строку
                bw.write(line);
                bw.newLine(); // Перенос строки
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }
    }
}
