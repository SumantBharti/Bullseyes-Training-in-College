public class Middlelinked list {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            list.insert(sc.nextInt());
        }
        list.display();
        Node middle = list.middle();
        System.out.println("Middle element is " + middle.data);
    }   
}
