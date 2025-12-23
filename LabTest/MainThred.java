
import java.util.concurrent.Semaphore;
import java.util.Scanner;

public class MainThred {
    public static double a,b,c;
    public static double r1,r2,r3,r4,r5,r6,r7;
    public static Semaphore s1 = new Semaphore(0);
    public static Semaphore s2 = new Semaphore(0);
    public static Semaphore s3 = new Semaphore(0);
    public static Semaphore s4 = new Semaphore(0);
    public static Semaphore s5 = new Semaphore(0);
    public static Semaphore s6 = new Semaphore(0);
    public static Semaphore s7 = new Semaphore(0);



    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new Thread(()-> {
            r1 = a*a;
            s1.release();
        });

        Thread t2 = new Thread(()-> {
            try{
            s1.acquire();
            }catch(InterruptedException e){}
            r2 = b + r1;
            s1.release();
            s2.release();
        });

        Thread t3 = new Thread(()-> {
            try{
            s2.acquire();
        }catch(InterruptedException e){}
            r3 = r2 / 2;
            s3.release();
        });

        Thread t4 = new Thread(()-> {
            r4 = Math.sqrt(c);
            s4.release();
        });

        Thread t5 = new Thread(()-> {
            try{
            s3.acquire();
            s4.acquire();
        }catch(InterruptedException e){}
            r5 = ( r3 + r4) * 3 ;
            s5.release();
        });

        Thread t6 = new Thread(()-> {
            r6 = a*c - b;
            s6.release();
        });

        Thread t7 = new Thread(()-> {
            try{
            s5.acquire();
            s6.acquire();
        }catch(InterruptedException e){}
            r7 = r5 + r6;

            System.out.println("The result is: " + r7);

        });





        Scanner scanner = new Scanner(System.in);
        System.out.println("enter a");
        a = scanner.nextDouble();
        System.out.println("enter b");
        b = scanner.nextDouble();
        System.out.println("enter c");
        c = scanner.nextDouble();
    
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
        t7.start();
        t7.join();



    }
    
}
