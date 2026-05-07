package Benchmark;

import Algorithm.Chan;
import Data.PointsFileReader;
import Points.Point;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Benchmark {
    private Chan chan;

    public Benchmark(){
        this.chan = new Chan();
    }
    private double arrayTime(Point[] points) {
        chan.reset();
        double startTime = System.nanoTime();
        List<Point> alg = chan.convexHull(points);
        double endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }

    private double listTime(List<Point> points) {
        chan.reset();
        double startTime = System.nanoTime();
        List<Point> alg = chan.convexHull(points);
        double endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }

    public void runBenchmark(String dataType) throws IOException {
        int[] sizes = {
                100, 200, 300, 400, 500,
                600, 700, 800, 900, 1000,
                1500, 2000, 2500, 3000, 3500,
                4000, 4500, 5000, 6000, 7000,
                8000, 9000, 10000
        };

        String resultFile = dataType + "_results.csv";
        try (PrintWriter writer = new PrintWriter(new FileWriter(resultFile))) {
            writer.println("Размер, Время_массив(мс), Время_список(мс), Итерации");

            for (int size : sizes) {
                String fileName = dataType + size;
                System.out.println("Обработка: " + fileName);

                try {
                    List<Point> points = PointsFileReader.readPoints(fileName);

                    Point[] pointsArray = points.toArray(new Point[0]);

                    double timeArray = arrayTime(pointsArray);
                    long iterationsArray = chan.getIterationCounter();

                    double timeList = listTime(points);
                    long iterationsList = chan.getIterationCounter();

                    long avgIterations = (iterationsArray + iterationsList) / 2;

                    writer.printf("%d,%.3f,%.3f,%d\n", size, timeArray, timeList, avgIterations);
                    System.out.printf("  Размер: %d, Массив: %.3f мс, Список: %.3f мс, Итераций: %d\n",
                            size, timeArray, timeList, avgIterations);

                } catch (IOException e) {
                    System.err.println("Ошибка чтения файла " + fileName + ": " + e.getMessage());
                }
            }
        }

        System.out.println("Результаты сохранены в " + resultFile);
    }
}
