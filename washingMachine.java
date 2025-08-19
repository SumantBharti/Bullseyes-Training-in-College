public class Washing Machine {
    public static void main(String[] args) {
        // Test the function with a sample weight
        System.out.println(getWashingTime(3500));  // Sample input
    }

    public static String getWashingTime(int weight) {
        // Check if the weight is out of the machine's capacity
        if (weight < 0 || weight > 7000) {
            return "OVERLOADED";
        }
        
        // Check for specific weight ranges and return the corresponding time estimate
        if (weight == 0) {
            return "0 minutes";
        } else if (weight <= 2000) {
            return "25 minutes";
        } else if (weight <= 4000) {
            return "35 minutes";
        } else {
            return "45 minutes";
        }
    }
}
 