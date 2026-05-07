package Data;

import Points.Point;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PointsFileReader {
    public static List<Point> readPoints(String fileName) throws IOException {
        List<Point> points = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Файл пуст");
            }

            int count = Integer.parseInt(line.trim());

            for (int i = 0; i < count; i++) {
                line = reader.readLine();
                if (line == null) break;

                String[] parts = line.trim().split(" ");
                if (parts.length >= 2) {
                    long x = Long.parseLong(parts[0]);
                    long y = Long.parseLong(parts[1]);
                    points.add(new Point(x, y));
                }
            }
        }

        return points;
    }
}
