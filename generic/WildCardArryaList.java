package generic;

import java.util.Arrays;

public class WildCardArryaList<T extends Number> {

    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    int size = 0;

    public WildCardArryaList() {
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
        //we cannot store string store only number
//        WildCardArrayList<String> c1 = new WildCardArrayList<>();
        //we can store only number values not string and object like that
        WildCardArryaList<Integer> c = new WildCardArryaList<>();
        for(int i=0;i<6;i++){
            c.add(2*i);
        }
//        System.out.println(c.get(3));
//        System.out.println(c.toString());
        c.add(34);
        System.out.println(c.toString());
    }
}

