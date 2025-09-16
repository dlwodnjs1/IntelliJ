package thread;

public class ThreadEx4 {

	public static void main(String[] args) {
		Thread th = new Thread(() -> {
				for (int i=0; i<5; i++) {
					System.out.println("띵");
					try {
						Thread.sleep(500);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}				
				}
		});
	
		th.start();
		
			for (int i=0; i<5; i++) {
				System.out.println("삐");
				try {
					Thread.sleep(500);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}

				
			}
		}
	}
