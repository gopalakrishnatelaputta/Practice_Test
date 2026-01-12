package com.example.demo.microservices;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.*;

public class CallableExample {
    public static void main(String[] args) {

        ExecutorService executorService= Executors.newSingleThreadExecutor();

        Callable<Integer> task=()->{
            System.out.println("Callable Running in :" + Thread.currentThread().getName());
            Thread.sleep(1000);
            return 100;
        };

        try{
            Future<Integer> future=executorService.submit(task);
            Integer result=future.get();
            System.out.println("Result from Callable : "+ result);

        } catch (ExecutionException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            executorService.shutdown();
        }

        ArrayList<String> list1=new ArrayList<>();

        list1.add("Gopala");
        list1.add("Krishna");
        list1.add("Telaputta");

        Iterator iterator=list1.iterator();

        while(iterator.hasNext()){
            String value= (String) String.valueOf(iterator.next());
            if(value.equals("Gopala")){
                list1.remove(value);
            }
        }
        System.out.println(list1);




    }
}
