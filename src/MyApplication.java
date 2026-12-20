import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Locale;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source.txt");

        Scanner sc = new Scanner(file);
        Shape shape = new Shape();

        while (sc.hasNext()) {
            String sx = sc.next().replace(',', '.');
            if (!sc.hasNext()){
                break;
            }
            String sy = sc.next().replace(',', '.');

            try {
                double x = Double.parseDouble(sx);
                double y = Double.parseDouble(sy);
                shape.addPoint(new Point(x, y));
            }catch (NumberFormatException _) {
            }
        }
        sc.close();

        System.out.println(shape.calculatePerimeter());
        System.out.println(shape.getLongest());
    }
}
