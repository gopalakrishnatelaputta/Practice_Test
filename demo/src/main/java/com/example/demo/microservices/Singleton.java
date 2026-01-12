package com.example.demo.microservices;

public class Singleton {
    private static volatile Singleton instance;

    private Singleton(){
        System.out.println("Singleton Instance Created");
    }
    public static Singleton getInstance(){
        if(instance==null){
            synchronized (Singleton.class){
                if(instance==null){
                    instance=new Singleton();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        Runnable task=()->{
            Singleton obj=Singleton.getInstance();
            System.out.println("Instance hashCode: "+ obj.hashCode());
        };
        Thread t1=new Thread(task);
        Thread t2=new Thread(task);
        Thread t3=new Thread(task);

        t1.start();
        t2.start();
        t3.start();
    }
}
