package com.example.demo.microservices;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Practice {
    public static void main(String[] args) {
        HashMap<Integer,String> hashMap=new HashMap<>();

        hashMap.put(1,"Gopala");
        hashMap.put(2,"Krishna");
        hashMap.put(3,"Telaputta");
        hashMap.put(4,"java");
        hashMap.put(5,"is");
        hashMap.put(6,"Awesome");

        //fetching keys using for loop with keySet();
        for (Integer key: hashMap.keySet()){
            System.out.println("Key  : "+key);
        }

        //Fetching values using for loop with values()
        for(String str:hashMap.values()){
            System.out.println("Values  : "+str);
        }

        //using entrySet() fetching Key and Value
        //System.out.println("Key  : "+entry.getKey()+"  Value : "+entry.getValue());
        for(Map.Entry<Integer,String>entry:hashMap.entrySet()){
            System.out.println("Key  : "+entry.getKey()+"  Value : "+entry.getValue());
        }

        //Fetching key and value using Iterator and EntrySet

        Iterator<Map.Entry<Integer,String>>entryIterator=hashMap.entrySet().iterator();

        while (entryIterator.hasNext()){
            Map.Entry<Integer,String>stringEntry=entryIterator.next();
            System.out.println("Key  : "+stringEntry.getKey()+"  Value : "+stringEntry.getValue());
        }

        //Using Lambda Expression
        hashMap.forEach((key,value)-> System.out.println(" " +key+"  "+value    ));

        //Using Streams

        hashMap.entrySet().stream().forEach(entry-> System.out.println("Stream" +
                "" +
                "   "+entry.getKey()+entry.getValue()));






    }

}
