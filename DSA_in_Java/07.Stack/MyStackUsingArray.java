
class MyStack
{
    int arr[];
    int top;
    int capacity;

    public MyStack(int capacity)
    {
        this.capacity=capacity;
        this.arr=new int[capacity];
        this.top=-1;
    }

    public boolean isEmpty()
    {
        return top==-1;
    }

    public boolean isFull()
    {
        return top==capacity-1;
    }

    public void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack Overflow");
            return;
        }
        
        arr[++top] = value;

    }

    public int pop() 
    {
        if (isEmpty()) 
        {
            System.out.println("Stack Underflow");
            return -1;
        }

        return arr[top--];
    }

    public int peek() 
    {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }

        return arr[top];
    }

    public void display() 
    {
        if(isEmpty()) 
        {
            System.out.println("Stack is Empty");
            return;
        }

        System.out.print("Stack: ");

        for(int i = 0; i <= top; i++) 
        {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public int size()
    {
        return top+1;
    }
}

public class MyStackUsingArray
{

    public static void main(String []args)
    {
        MyStack stack=new MyStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Top element: " + stack.peek());

        System.out.println("Removed: " + stack.pop());
        System.out.println("Removed: " + stack.pop());

        stack.display();

        System.out.println("Top element: " + stack.peek());
        System.out.println("Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());
        System.out.println("Is Full: " + stack.isFull());

    }
}