class th extends Thread{
    public void run()
    {
        System.out.println("The thread is running...");
    }
}
public class ClassThread {
    public static void main(String args[])
    {
        th t= new th();
        t.start();
    }
}