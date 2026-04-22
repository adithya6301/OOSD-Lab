class BookingThread implements Runnable{
	
	private String processName;
	
	BookingThread(String processName){
		this.processName = processName;
	}
	
	public void run() {
		for(int i=0;i<3;i++) {
			System.out.println("\n"+processName+"-Processing Step "+(i+1));
			Thread.yield();
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				System.out.println("\nThread Interrupted");
			}
		}
		System.out.println(processName+" Completed");
		
	}
}
public class sample3 {
	public static void main(String[] args) {
		BookingThread task1 = new BookingThread("Room Booking");
		BookingThread task2 = new BookingThread("Payment Processing");
		
		Thread t1 = new Thread(task1);
		Thread t2 = new Thread(task2);
		
		t1.start();
		try {
			t1.join();
		}catch(InterruptedException e) {
			System.out.println("Main Thread Interrupted!!!");
		}
		
		t2.start();
		try {
		    t2.join();
		} catch(InterruptedException e) {
		    System.out.println("Main Thread Interrupted!!!");
		}

		System.out.println("Main Thread Completed");
	}
}
