package Generics;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class myArrayList2 implements List<String> {

    @Override
    protected Object clone() throws CloneNotSupportedException {
        // TODO Auto-generated method stub
        return super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        // TODO Auto-generated method stub
        return super.equals(obj);
    }

    @Override
    protected void finalize() throws Throwable {
        // TODO Auto-generated method stub
        super.finalize();
    }

    @Override
    public int hashCode() {
        // TODO Auto-generated method stub
        return super.hashCode();
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }

    @Override
    public boolean add(String e) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void add(int index, String element) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean addAll(Collection<? extends String> c) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean addAll(int index, Collection<? extends String> c) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void addFirst(String e) {
        // TODO Auto-generated method stub
        List.super.addFirst(e);
    }

    @Override
    public void addLast(String e) {
        // TODO Auto-generated method stub
        List.super.addLast(e);
    }

    @Override
    public void clear() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public boolean contains(Object o) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public String get(int index) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String getFirst() {
        // TODO Auto-generated method stub
        return List.super.getFirst();
    }

    @Override
    public String getLast() {
        // TODO Auto-generated method stub
        return List.super.getLast();
    }

    @Override
    public int indexOf(Object o) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public boolean isEmpty() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Iterator<String> iterator() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int lastIndexOf(Object o) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public ListIterator<String> listIterator() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public ListIterator<String> listIterator(int index) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean remove(Object o) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public String remove(int index) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public String removeFirst() {
        // TODO Auto-generated method stub
        return List.super.removeFirst();
    }

    @Override
    public String removeLast() {
        // TODO Auto-generated method stub
        return List.super.removeLast();
    }

    @Override
    public void replaceAll(UnaryOperator<String> operator) {
        // TODO Auto-generated method stub
        List.super.replaceAll(operator);
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public List<String> reversed() {
        // TODO Auto-generated method stub
        return List.super.reversed();
    }

    @Override
    public String set(int index, String element) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int size() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public void sort(Comparator<? super String> c) {
        // TODO Auto-generated method stub
        List.super.sort(c);
    }

    @Override
    public Spliterator<String> spliterator() {
        // TODO Auto-generated method stub
        return List.super.spliterator();
    }

    @Override
    public List<String> subList(int fromIndex, int toIndex) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Object[] toArray() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public <T> T[] toArray(T[] a) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Stream<String> parallelStream() {
        // TODO Auto-generated method stub
        return List.super.parallelStream();
    }

    @Override
    public boolean removeIf(Predicate<? super String> filter) {
        // TODO Auto-generated method stub
        return List.super.removeIf(filter);
    }

    @Override
    public Stream<String> stream() {
        // TODO Auto-generated method stub
        return List.super.stream();
    }

    @Override
    public <T> T[] toArray(IntFunction<T[]> generator) {
        // TODO Auto-generated method stub
        return List.super.toArray(generator);
    }

    @Override
    public void forEach(Consumer<? super String> action) {
        // TODO Auto-generated method stub
        List.super.forEach(action);
    }
    
}
