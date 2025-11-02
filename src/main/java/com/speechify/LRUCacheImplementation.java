package com.speechify;
import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheImplementation<T> implements LRUCache<T> {

    int capacity;
    LinkedHashMap<String, T> cache;

    public LRUCacheImplementation(int capacity){
        this.capacity = capacity;
        this.cache = new LinkedHashMap<String, T>(capacity, 0.75f, true){
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, T> oldest){
                return size() > capacity;
            }
        };
    }

    @Override
    public T get(String key){
        return cache.getOrDefault(key, null);
    }

    @Override
    public void set(String key, T value){
        cache.put(key, value);
    }

}
