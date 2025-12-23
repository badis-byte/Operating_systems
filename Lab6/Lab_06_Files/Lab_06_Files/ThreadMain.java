//This lab has been prepared by Dr. Karim Lounis — ENSIA 2022/2023. 2Y Operating Systems
import  java.security.*;
import java.math.BigInteger;

public class ThreadMain { //main class

	//This is the captured challenge
	public static String challenge = "challenge_sequence";
	//This is the captured response to the challenge
	public static String captured = "9d0fdfe9fd57262509e7f9bfea70ea5b";
	//When set to True, this variable is to indicates that a thread has found the password
	public static boolean found = false;
    //Variables needed for computing the cracking time
    public static long elapsedTime;
    public static long startTime;
	
	public static void main(String[] args) 
	{
		
		//Creating three threads
		ThreadChild t_1 = new ThreadChild(1,'a');
		ThreadChild t_2 = new ThreadChild(2, 'e');
		ThreadChild t_3 = new ThreadChild(3, 'o');
		
		
		//Main message
		System.out.println("[Main]>> Cracking in progress...");
		
		//Start chronometer
		startTime = System.nanoTime();
		
		//Start threads
		t_1.start();
		t_2.start();
		t_3.start();
		
		//Join threads (wait for their termination)
		try{
				t_1.join();
				t_2.join();
				t_3.join();
			
				//stop chronometer
				elapsedTime = System.nanoTime() - startTime;
			
				//Print out the cracking time (in seconds)
				System.out.println("[Main]>> Cracked in "+elapsedTime/1000000000+" seconds.");
			}
			catch(Exception e){}
		
	}//end of main

}//end of class

