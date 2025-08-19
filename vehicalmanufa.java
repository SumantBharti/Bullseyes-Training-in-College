package TCS coding.java;

public class vehicalmanufa class{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int V = scanner.nextInt();
        int W = scanner.nextInt(); 
        if (W % 2 != 0 || W <= 2 || V >= W) {
            System.out.println("INVALID INPUT");
            return;
        }
        int FW = (W - 2 * V) / 2;
        
        if (FW < 0 || (W - 2 * V) % 2 != 0) {
            System.out.println("INVALID INPUT");
            return;
        }    
        int TW = V - FW;
        System.out.println("TW=" + TW + " FW=" + FW);
    }
}
