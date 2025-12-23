// This file defines class "Synch".  This class contains all the semaphores
// and variables needed to coordinate the instances of the Reader and Writer
// classes.  

import java.util.concurrent.*;

import java.util.Queue;

public class Synch {

  public static Semaphore mutex; 
  public static Semaphore wrt;
  public static int readcount = 0;

  public static boolean writer = false;
  public static Semaphore writerbool;

  public static Semaphore wrtq;
  public static Semaphore readq;

  public static Queue<Writer> wrtqueue;
  public static Queue<Reader> readqueue;

}  // end of class "Synch"

