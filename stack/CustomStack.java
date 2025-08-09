package stack;

public class CustomStack {
    protected int[] data;
    public static final int DEFAULT_CAPACITY = 10;

    public CustomStack(){
        this(DEFAULT_CAPACITY);
    }

    public CustomStack(int size){
        this.data=new int[size];
    }

    int ptr = -1;
    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full");
            return false;
        }
        ptr++;
        data[ptr]=item;
        return  true;
    }

    public int pop() throws Exception {
        if(isEmpty()){
            throw new Exception("Stack is Empty");
        }

        return data[ptr--];
    }

    public int peek() throws Exception{
        if(isEmpty()){
            throw new Exception("Stack is Empty");
        }
        return data[ptr];
    }

    public boolean isFull(){
        return ptr == data.length-1;
    }

    public boolean isEmpty(){
        return ptr == -1;
    }
}
