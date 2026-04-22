class roomCleaningThread extends Thread{
	private String roomName;
	
	roomCleaningThread(String roomName){
		this.roomName = roomName;
	}
	
	@Override
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println("\n"+roomName+"- Cleaning Step "+(i+1)+" Completed");
			try {
				Thread.sleep(500);
			}
			catch(InterruptedException e) {
				System.out.println("\nThread Interrupted");
			}
		}
	}
}

public class example1 {
	public static void main(String[] args) {
		roomCleaningThread t1 = new roomCleaningThread("Room 101");
		roomCleaningThread t2 = new roomCleaningThread("Room 102");
		
		t1.start();
		t2.start();
	}
}
