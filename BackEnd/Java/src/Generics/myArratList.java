package Generics;

import java.util.Arrays;

public class myArratList<E> {
    Object[] obj = new Object[10];
    int size;
    
    public boolean add(E e){
        obj[size] = 0;
        size++;
        return true;
    }

    public E get(int index){
        return (E)obj[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(obj);
    }

    
}
