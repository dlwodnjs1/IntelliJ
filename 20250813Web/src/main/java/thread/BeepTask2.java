package thread;

public class BeepTask2 extends Thread {

	@Override
	public void run() {
		for (int i=0; i<5; i++) {
			System.out.println("삐");
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}		super.run();
		}
	}
}
