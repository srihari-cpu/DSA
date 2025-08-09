package generic;

import java.util.Arrays;

public class CustomArryaList {

    private int[] data;
    private static int DEFAULT_SIZE = 10;
    int size = 0;

    public CustomArryaList() {
        data = new int[DEFAULT_SIZE];
    }
    public void add(int num){
        if(isFull()){
            resize();
        }
        data[size++]=num;
    }
    public boolean isFull(){
        return size == data.length;
    }
    public void resize(){
        int[] temp = new int[data.length*2];
        for(int i=0 ;i<data.length;i++){
            temp[i]=data[i];
        }
        data = temp;
    }

    public int remove(){
        int removed=data[--size];
        return removed;
    }
    public int get(int index){
        return data[index];
    }
    public int size(){
        return size;
    }
    public void set(int index, int value){
        data[index] = value;
    }

    @Override
    public String toString() {
        return "CustomArryaList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public static void main(String[] args) {
        CustomArryaList c = new CustomArryaList();
        for(int i=0;i<6;i++){
            c.add(2*i);
        }
        System.out.println(c.get(3));
        System.out.println(c.toString());
    }
}

