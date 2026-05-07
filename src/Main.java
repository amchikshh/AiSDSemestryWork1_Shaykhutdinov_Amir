import Data.DataGenerator;

import Algorithm.*;
import Benchmark.*;
import Data.*;
import Points.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args){
        DataGenerator generator = new DataGenerator();
        try {
            generator.runGenerator();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("ТЕСТИРОВАНИЕ НА СЛУЧАЙНЫХ ДАННЫХ");
        Benchmark benchmark = new Benchmark();
        try {
            benchmark.runBenchmark("RandomData");
        } catch (IOException e) {
            System.err.println("Ошибка при тестировании RandomData: " + e.getMessage());
        }

        System.out.println();

        System.out.println("ТЕСТИРОВАНИЕ НА КЛАСТЕРИЗОВАННЫХ ДАННЫХ");
        try {
            benchmark.runBenchmark("ClusteredData");
        } catch (IOException e) {
            System.err.println("Ошибка при тестировании ClusteredData: " + e.getMessage());
        }

        System.out.println("\nТЕСТИРОВАНИЕ ЗАВЕРШЕНО");
        System.out.println("Результаты сохранены в файлы:");
        System.out.println("  - RandomData_results.csv");
        System.out.println("  - ClusteredData_results.csv");
    }
}
