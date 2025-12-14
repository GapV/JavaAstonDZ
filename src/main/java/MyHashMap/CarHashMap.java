package MyHashMap;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CarHashMap implements CarMap{

    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Entry[] array = new Entry[INITIAL_CAPACITY];
    private int size = 0;


    @Override
    public void put(CarOwner key, Car value) {
        if (size >= (array.length * LOAD_FACTOR)){
            increaseArray();
        }
        boolean put = put(key, value, array);
        if (put){
            size++;
        }
    }


    private boolean put(CarOwner key, Car value, Entry[] dst) {
        int position = getElementPositon(key, dst.length);
        Entry existenElemment = dst[position];
        if (existenElemment == null) {
            Entry enty = new Entry(key, value, null);
            dst[position] = enty;
            return true;
        } else {
            while (true) {
                if (existenElemment.key.equals(key)) {
                    existenElemment.value = value;
                    return false;
                } else if (existenElemment.next == null) {
                    existenElemment = new Entry(key, value, null);
                    return true;
                }
                existenElemment = existenElemment.next;

            }
        }
    }


    @Override
    public Car get(CarOwner key) {
        int position = getElementPositon(key, array.length);
        Entry existenElemment = array[position];
        while (existenElemment != null){
            if (existenElemment.key.equals(key)){
                return existenElemment.value;
            }
            existenElemment = existenElemment.next;

        }
        return null;
    }

    @Override
    public Set<CarOwner> keySet() {
        Set<CarOwner> resalt = new HashSet<>();
        for (Entry entry : array){
            Entry existenElemment = entry;
            while (existenElemment != null){
                resalt.add(existenElemment.key);
                existenElemment = existenElemment.next;
            }
        }

        return resalt;
    }

    @Override
    public List<Car> values() {
       List<Car> resalt = new ArrayList<>();
        for (Entry entry : array){
            Entry existenElemment = entry;
            while (existenElemment != null){
                resalt.add(existenElemment.value);
                existenElemment = existenElemment.next;
            }
        }
        return resalt;
    }

    @Override
    public boolean remove(CarOwner key) {
        int position = getElementPositon(key, array.length);
        Entry existenElemment = array[position];
        if (existenElemment != null && existenElemment.key.equals(key)){
            array[position] = existenElemment.next;
            size--;
            return true;
        } else {
            while (existenElemment != null){
                Entry nextElemment = existenElemment.next;
                if (nextElemment == null){
                    return false;
                }
                if (nextElemment.key.equals(key)){
                    existenElemment.next = nextElemment.next;
                    size--;
                    return true;
                }
                existenElemment = existenElemment.next;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        array = new Entry[INITIAL_CAPACITY];
        size = 0;

    }

    private int getElementPositon(CarOwner carOwner, int arrayLength) {
        return Math.abs(carOwner.hashCode() % arrayLength);
    }

    private void increaseArray(){
        Entry[] newArray = new Entry[array.length * 2 ];
        for (Entry entry : array){
            Entry existenElemment = entry;
            while (existenElemment != null){
                put(existenElemment.key, existenElemment.value, newArray);
                existenElemment = existenElemment.next;
            }
        }
        array = newArray;

    }
    private static class Entry{
        private CarOwner key;
        private Car value;
        private Entry next;

        public Entry(CarOwner key, Car value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
