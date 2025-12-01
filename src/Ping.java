
public class Ping extends Thread {

	public Ping() {
		super("Ping");
	}

	public void run() {
		for (int i = 0; i < 3000; i++) {
			System.out.println("Thread Ping:" + i);
		}
		System.out.println("Finalitzant thread Ping.");
	}

}
