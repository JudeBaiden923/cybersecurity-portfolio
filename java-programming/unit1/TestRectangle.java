package unit1;

import java.util.Random;

class Rectangle {
    private int length;
    private int width;
    private static int numOfRectangles = 0;

    public Rectangle() {
        numOfRectangles++;
    }

    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
        numOfRectangles++;
    }

    public int getLength() { return length; }
    public int getWidth() { return width; }
    public static int getNumOfRectangles() { return numOfRectangles; }
    public void setLength(int length) { this.length = length; }
    public void setWidth(int width) { this.width = width; }
    public boolean isSquare() { return length == width; }

    @Override
    public String toString() {
        return "Length: " + length + ", Width: " + width;
    }
}

public class TestRectangle {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle();
        Rectangle rect2 = new Rectangle(10, 20);
        System.out.println(rect1);
        System.out.println(rect2);

        Random rand = new Random();
        int size = rand.nextInt(15) + 1;
        Rectangle[] rectangles = new Rectangle[size];
        for (int i = 0; i < rectangles.length; i++) {
            int length = rand.nextInt(41) + 10;
            int width = rand.nextInt(41) + 10;
            rectangles[i] = new Rectangle(length, width);
        }
        System.out.println("Total rectangles: " + Rectangle.getNumOfRectangles());
        boolean foundSquare = false;
        for (Rectangle rectangle : rectangles) {
            if (rectangle.isSquare()) {
                System.out.println("Square - Length: " + rectangle.getLength()
                    + ", Width: " + rectangle.getWidth());
                foundSquare = true;
            }
        }
        if (!foundSquare) {
            System.out.println("There are no squares in the object array.");
        }
    }
}
