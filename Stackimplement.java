public class Stackimplement {
    Node top;
    class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public void push(int data) {
        Node newNode = new Node(data);
        if (top == null) {
            top = newNode;
        } else {
            newNode.next = top;
            top = newNode;
        }
    }
    public void pop() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Popped element is " + top.data);
            top = top.next;
        }
    }
    public void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null with top as " + top.data);
    }
    public static void main(String[] args) {
        Stackimplement stack = new Stackimplement();
        stack.push(10);
        stack.push(54);
        stack.push(32);
        stack.push(64);
        stack.push(22);
        stack.display();
        stack.pop();
        stack.display();
    }
}
