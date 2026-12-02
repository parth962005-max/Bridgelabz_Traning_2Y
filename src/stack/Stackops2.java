package stack;

public class Stackops2 {

    int arr[] = new int[5];
    int top = 0;

    // Push operation
    public void push(int data) {
        if (top == arr.length) {
            System.out.println("Stack Overflow");
        } else {
            arr[top] = data;
            top++;
        }
    }

    // Display operation
    public void display() {
        if (top == 0) {
            System.out.println("Stack is Empty");
            return;
        }

        for (int i = top - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Pop operation
    public int pop() {
        if (top == 0) {
            System.out.println("Stack Underflow");
            return -1;
        }

        top--;
        int data = arr[top];
        arr[top] = 0;

        return data;
    }

    public static void main(String[] args) {

        Stackops s = new Stackops();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Stack elements:");
        s.display();

        System.out.println("Popped element: " + s.pop());

        System.out.println("Stack after pop:");
        s.display();
    }
}