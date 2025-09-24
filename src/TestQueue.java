import java.util.ArrayList;

public class TestQueue {
    public static void main(String[] args){
        ArrayQueue intQueue = new ArrayQueue(30);
        try{
        intQueue.enQueue("I");
        intQueue.enQueue("Like");
        intQueue.enQueue("IT");
        intQueue.enQueue("306");
        System.out.println(intQueue.toString());
        System.out.println(intQueue.getSize());
        System.out.println(intQueue.deQueue());
        System.out.println(intQueue.deQueue());
        System.out.println(intQueue.deQueue());
        System.out.println(intQueue.toString()); 
        }catch(IllegalArgumentException ex ){
            System.out.println(ex.getMessage());
        }
    }
}