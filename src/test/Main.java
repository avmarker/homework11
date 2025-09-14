package test;

import java.io.FileWriter;        // Для записи в файл
import java.io.PrintWriter;       // Для упрощенной записи в файл
import java.util.*;               // Для коллекций
import java.util.stream.*;        // Для потоковых операций
import model.Car;                 // Импорт класса Car
import repository.CarsRepository; // Интерфейс
import repository.CarsRepositoryImpl; // Реализация

public class Main {
    public static void main(String[] args) {
        String dataFile = "data/cars.txt";          // Путь к исходным данным
        String outputFile = "data/output.txt";      // Путь к конечному файлу

        // Создаем репозиторий
        CarsRepository repo = new CarsRepositoryImpl();

        // Загружаем машины из файла
        ((CarsRepositoryImpl) repo).loadFromFile(dataFile);

        // Получаем список всех машин
        List<Car> cars = repo.getAllCars();

        // Выводим все машины в консоль
        System.out.println("Автомобили в базе:");
        System.out.println("Number Model Color Mileage Cost");
        for (Car c : cars) {
            System.out.println(c); // Используется переопределение toString()
        }

        // ---- 1. Номера автомобилей по цвету или пробегу ----
        String colorToFind = "Black";    // Можно поменять нужный цвет
        int mileageToFind = 0;           // Пробег
        List<String> filteredNumbers = cars.stream()
                .filter(c -> c.getColor().equalsIgnoreCase(colorToFind) || c.getMileage() == mileageToFind)
                .map(Car::getNumber)
                .collect(Collectors.toList());

        System.out.println("\nНомера автомобилей по цвету или пробегу:");
        for (String num : filteredNumbers) {
            System.out.println(num);
        }

        // ---- 2. Уникальные модели в диапазоне цен ----
        int n = 700; // минимальная цена в тыс.
        int m = 800; // максимальная цена
        long countModels = cars.stream()
                .filter(c -> c.getCost() >= n * 1000 && c.getCost() <= m * 1000)
                .map(Car::getModel)
                .distinct()
                .count();

        System.out.println("\nУникальные автомобили в диапазоне цен от " + n + " до " + m + " тыс.: " + countModels + " шт.");

        // ---- 3. Цвет автомобиля с минимальной стоимостью ----
        Optional<Car> minCarOpt = cars.stream().min(Comparator.comparingLong(Car::getCost));
        if (minCarOpt.isPresent()) {
            System.out.println("Цвет автомобиля с минимальной стоимостью: " + minCarOpt.get().getColor());
        }

        // ---- 4. Средняя цена модели ----
        String modelAvg = "Toyota"; // Можно менять
        double avgCost = cars.stream()
                .filter(c -> c.getModel().equalsIgnoreCase(modelAvg))
                .collect(Collectors.averagingLong(Car::getCost));
        System.out.printf("Средняя стоимость модели %s: %.2f%n", modelAvg, avgCost);

        // Заполнение итогового файла
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("Автомобили в базе:");
            pw.println("Number Model Color Mileage Cost");
            for (Car c : cars) {
                pw.println(c);
            }

            pw.println("\nНомера по цвету или пробегу:");
            for (String num : filteredNumbers) {
                pw.println(num);
            }

            pw.println("\nУникальные модели в диапазоне цен: " + countModels + " шт.");
            pw.println("Цвет автомобиля с минимальной стоимостью: " +
                    (minCarOpt.isPresent() ? minCarOpt.get().getColor() : "Не найдено"));
            pw.printf("Средняя цена модели %s: %.2f%n", modelAvg, avgCost);
        } catch (Exception e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
    }
}

