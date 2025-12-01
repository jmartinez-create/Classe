
public class Pong extends Thread {

	public Pong() {
		super("Pong");
	}

	public void run() {
		for (int i = 0; i < 3000; i++) {
			System.out.println("Thread Pong:" + i);
		}
		System.out.println("Finalitzant thread Pong.");
	}

}
