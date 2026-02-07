class th implements Runnable{
    public void run()
    {
        System.out.println("The thread is running...");
    }
}
public class InterfaceThread{
    public static void main(String args[])
    {
        th t= new th();
        Thread t1= new Thread(t);
        t1.start();
    }
}