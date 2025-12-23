
import java.util.concurrent.Semaphore;





class ThreadChild extends Thread{

	public void run(){
	
	for(int i=0; i<5000; i++){
	try{ ThreadMain.S.acquire(); }
	catch(Exception e){ i-- ; continue;}
	ThreadMain.counter++;
	ThreadMain.S.release();
	
	
	}
	
	}
}
