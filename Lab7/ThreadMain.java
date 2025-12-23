import java.util.concurrent.Semaphore;





class ThreadMain{
	
public static Semaphore S = new Semaphore(1, true);
public static int counter = 0;



	public static void main(String[] args){
	
	ThreadChild t1 = new ThreadChild();
	ThreadChild t2 = new ThreadChild();
	ThreadChild t3 = new ThreadChild();
	
		
		
	t1.run();
	t2.run();
	t3.run();
		
		
	try{ 
		t1.join();
		t2.join();
		t3.join();
		
	 }catch( Exception e){}
	 
	 System.out.println("the value of the counter is: "+counter+"!!");
	}



}



