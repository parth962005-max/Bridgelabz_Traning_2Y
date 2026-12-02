package stack;


import java.util.Scanner;
import java.util.Stack;


public class Stackops{

    public static void main(String[] args) {

        Stackops s = new Stackops();

        // Push elements
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);

        System.out.println("Stack elements:");
        s.display();

        System.out.println("\nPopped element: " + s.pop());

        System.out.println("Stack after pop:");
        s.display();
    }


    int arr[]=new int[5];
    int top=0;


    public void push(int data)
    {
        arr[top]=data;
        top++;
    }


    public void display()
    {
        for(int n : arr)
        {
            System.out.print(n+" ");
        }
    }


    public int pop()
    {
        int data;
        top--;
        data=arr[top];
        arr[top]=0;


        return data;

    }

}