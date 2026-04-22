class roomCleaning implements Runnable{
	private String roomName;
	
	roomCleaning(String roomName){
		this.roomName = roomName;
	}
	
	@Override
	public void run() {
		for(int i=0;i<3;i++) {
			System.out.println("\n"+roomName+"-Cleaning Step "+(i+1)+" Completed");
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				System.out.println("\nThread Interrupted!!!");
			}
		}
	}
}

class foodDelivery implements Runnable{
	private String roomName;
	
	foodDelivery(String roomName){
		this.roomName = roomName;
	}
	
	@Override
	public void run() {
		for(int i=0;i<3;i++) {
			System.out.println("\n"+roomName+"-Food item: "+(i+1)+" Delivery Completed");
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				System.out.println("\nThread Interrupted!!!");
			}
		}
	}
}

class maintenance implements Runnable{
	private String roomName;
	
	maintenance(String roomName){
		this.roomName = roomName;
	}
	
	@Override
	public void run() {
		System.out.println("\n"+roomName+"-Maintenance Completed");
		try {
			Thread.sleep(500);
		}catch(InterruptedException e) {
			System.out.println("\nThread Interrupted!!!");
		}
	}
}


public class prg1 {
	public static void main(String[] args) {
		roomCleaning task1 = new roomCleaning("Room 101");
		foodDelivery task2 = new foodDelivery("Room 101");
		maintenance task3 = new maintenance("Room 101");
		
		Thread t1 = new Thread(task1);
		Thread t2 = new Thread(task2);
		Thread t3 = new Thread(task3);
		
		t1.start();
		t2.start();
		t3.start();
	}
}