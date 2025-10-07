public class Main {
    public static void attemptToChangePrimitive(int val) {
        System.out.println("Inside method, parameter 'val' starts as: " + val);
        val = 99; // Local change
        System.out.println("Inside method, parameter 'val' is now: " + val);
    }

    public static void resetPoint(Point p) {
        System.out.println("Inside resetPoint, got: (" + p.x + ", " + p.y + ")");
        p.move(0, 0);
        p = new Point(0, 0);
        System.out.println("Inside resetPoint, reassigned local 'p' to (0,0)");
    }

    // Used for Exercise 5
    public static int sumCoordinates(Point... points) {
        // Implementation needed for Exercise 5
        int sum = 0;
        for (Point pt : points) {
            if (pt != null) sum += pt.x;
        }
        return sum;
    }

    public static void main(String[] args) {
        // --- Implement all exercises here ---
        // --- Exercise 1 ---
        Point startPoint = new Point(10, 20);
        System.out.println("startPoint.x = " + startPoint.x);
        startPoint.move(5, -3);
        startPoint.printState();    
        
        // --- Exercise 2 ---
        int originalValue = 50;
        attemptToChangePrimitive(originalValue);
        System.out.println("After method, originalValue = " + originalValue);
        Point refPoint = new Point(7, 8);
        System.out.print("Before resetPoint: "); refPoint.printState();
        resetPoint(refPoint);
        System.out.print("After resetPoint: "); refPoint.printState();

        // --- Exercise 3 ---
        Point origin = new Point();
        origin.printState();

        // --- Exercise 4 ---
        Microwave m1 = new Microwave(800, 300);

        // --- Exercise 5 ---
        int sum1 = sumCoordinates(new Point(1,2), new Point(3,4), new Point(5,6));
        System.out.println("Sum of x (individual) = " + sum1);

        Point[] pts = { new Point(10,10), new Point(20,20), new Point(30,30) };
        int sum2 = sumCoordinates(pts);
        System.out.println("Sum of x (array) = " + sum2);

        // --- Exercise 6 ---
        m1.printDescription();

        // --- Exercise 7 ---
        Device d1 = new Device(100);
        Microwave m1 = new Microwave(800, 300);

        Device polyDevice = m1;
        polyDevice.printDescription();

        // --- Exercise 8 ---
        if (polyDevice instanceof Microwave) {
            Microwave casted = (Microwave) polyDevice;
            casted.heatFood();
        }
    }

}
