// Exercise 4 
public class Microwave extends Device {
    private int maxTime;

    public Microwave(int startPower, int maxCookingTime) {
        super(startPower);
        this.model = "Microwave";
        this.maxTime = maxCookingTime;
        System.out.println("--- Microwave initialized. ---");
    }

    // Exercise 6
    @Override
    public void printDescription() {
        super.printDescription();
        System.out.println("Max cooking time: " + maxTime);
    }

    // Exercise 8: Class-specific behavior
    public void heatFood() {
        System.out.println("Food is heating.");
    }
}