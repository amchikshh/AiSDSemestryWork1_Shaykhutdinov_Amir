package Data;

import Points.Point;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {
    private static final Random num = new Random(50);
    public static void generateRandomPoints(String fileName, int count, int maxCord) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))){
            writer.println(count);
            for (int i = 0; i < count; i++){
                long x = num.nextInt(maxCord * 2) - maxCord;
                long y = num.nextInt(maxCord * 2) - maxCord;
                writer.println(x + " " + y);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void generateClusteredPoints(String fileName, int count, int maxCord) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println(count);

            int centersNum = Math.max(1, count / 100);
            List<Point> centers = new ArrayList<Point>();

            for (int i = 0; i < centersNum; i++){
                long cx = num.nextInt(maxCord * 2) - maxCord;
                long cy = num.nextInt(maxCord * 2) - maxCord;
                centers.add(new Point(cx, cy));
            }

            for (int i = 0; i < count; i++){
                Point center = centers.get(num.nextInt(centers.size()));

                long x = center.x + num.nextInt(100) - 50;
                long y = center.y + num.nextInt(100) - 50;

                writer.println(x + " " + y);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void runGenerator() throws IOException {
        int[] sizes = {
                100, 200, 300, 400, 500,
                600, 700, 800, 900, 1000,
                1500, 2000, 2500, 3000, 3500,
                4000, 4500, 5000, 6000, 7000,
                8000, 9000, 10000
        };

        for (int size : sizes){
            String fileName1 = "RandomData" + size;
            generateRandomPoints(fileName1, size, 10000);
            String fileName2 = "ClusteredData" + size;
            generateClusteredPoints(fileName2, size, 1000);
        }
    }
}
