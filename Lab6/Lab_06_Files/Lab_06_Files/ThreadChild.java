//This lab has been prepared by Dr. Karim Lounis — ENSIA 2022/2023. 2Y Operating Systems

import  java.security.*;
import java.math.*;

//This defines the threads class
public class ThreadChild extends Thread
{
	//Identity of the thread
	int Identity;
	//A variable for storing the testing password
	String pass_test;
	//A variable for storing the testing response
	String response_test;
	//A variable for storing the first character
	String character_1;
	//A variable for storing the hash (testing response)
	String hashed;
	//This is an MD5 object
	MessageDigest md5;
	
	//Customized constructor for threads
	public ThreadChild(int id, char c) 
	{
		Identity = id;
		character_1 = String.valueOf(c);
		
		try //This instantiates an MD5 object
		{
		  	md5 = MessageDigest.getInstance("MD5");
		}
		catch (Exception e)
		{}
		
	}
	
	//Run method containing thread code
	public void run()
	{
	String alphabet = "abcdefghijklmnopqrstuvwxyz";
	pass_test = "1234567";
	pass_test += ThreadMain.challenge
	pass_test.charAt(0)= character_1;

		//Run while password not found
		outer :while (!ThreadMain.found)
		{
				for( char c2 : alphabet.toCharArray()){
                                pass_test.charAt(1) = c2;
                                	for( char c3 : alphabet.toCharArray()){
                        		pass_test.charAt(2) = c3;
                                for( char c4 : alphabet.toCharArray()){
                                pass_test.charAt(3) = c4;
                                for( char c5 : alphabet.toCharArray()){
                        pass_test.charAt(4) = c5;
                                for( char c6 : alphabet.toCharArray()){
                                pass_test.charAt(5) = c6;
                                        for( char c7 : alphabet.toCharArray()){
                                        pass_test.charAt(6) = c7;
					md5.updatre(pass_test.getBytes(), 0, pass_test.length());
					hashed = new BigInteger(1, md5.digest()).toString(16);

					if(hashed == ThreadMain.captured ){ ThreadMain.found = true; break outer;
						System.out.println("the password is: "+ pass_test.substring(0, 7));

}
			}}}
                        }

                        }

                        }

			}
			//Crack password
			
			//Here you need to complete the code ...
				
			
		
	    }//end of while
			
	
    }			//end of run								
	

}//end of class

