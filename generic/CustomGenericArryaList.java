package generic;

import java.util.Arrays;

public class CustomGenericArryaList<T> {

    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    int size = 0;

    public CustomGenericArryaList() {
        data = new Object[DEFAULT_SIZE];
    }
    public void add(T num){
        if(isFull()){
            resize();
        }
        data[size++]=num;
    }
    public boolean isFull(){
        return size == data.length;
    }
    public void resize(){
        Object[] temp = new Object[data.length*2];
        for(int i=0 ;i<data.length;i++){
            temp[i]=data[i];
        }
        data = temp;
    }

    public T remove(){
        T removed = (T)(data[--size]);
        return removed;
    }
    public T get(int index){

        return (T)(data[index]);
    }
    public int size(){
        return size;
    }
    public void set(int index, T value){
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
        CustomGenericArryaList<Integer> c = new CustomGenericArryaList<>();
        for(int i=0;i<6;i++){
            c.add(2*i);
        }
//        System.out.println(c.get(3));
//        System.out.println(c.toString());
        c.add(34);
        System.out.println(c.toString());
    }
}

