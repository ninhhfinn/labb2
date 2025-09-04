/**
 * @description:  This class represents Rectangle
 * @author:  BuiManhNinh
 * @version: 1.0
 * @created: 2:37:59 PM
 */

package iuh.fit.khmt;
import java.util.Scanner;
public class TestRectangle {
	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter length: ");
            double length = scanner.nextDouble();

            System.out.print("Enter width: ");
            double width = scanner.nextDouble();

            Rectangle rect = new Rectangle(length, width);

            System.out.println("Rectangle Info: " + rect.toString());
            System.out.println("Area: " + rect.getArea());
            System.out.println("Perimeter: " + rect.getPerimeter());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}