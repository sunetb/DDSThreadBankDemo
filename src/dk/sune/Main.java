package dk.sune;


public class Main {

	static int TRANSACTIONS_PER_CUSTOMER = 100;
	static Bank bank = new Bank();

	static long t1;
	static long t2;
	static Thread a, b, c, d;

	public static void main(String[] args) {
		t1 = System.currentTimeMillis();

		a = new Thread(new Customer(10, 0, "A"));
		a.start();
		b = new Thread(new Customer(-10, 2, "B"));
		b.start();
		c = new Thread(new Customer(1, 4, "C"));
		c.start();
		d = new Thread(new Customer(-1, 6, "D"));
		d.start();

		new UpdateStatus().run();



	}

	static class Customer implements Runnable {
		private int amount;
		private int waitingTime;
		private String name;

		public Customer(int amount, int waitingTime, String name) {
			this.name = name;
			this.amount = amount;
			this.waitingTime = waitingTime;
		}

		public void run() {
			for (int i = 0; i < TRANSACTIONS_PER_CUSTOMER; i++) {
				//
				System.out.println("Customer " + name + " Transaction no. " + (1 + i));
				System.out.println("\t" + name + ": Account balance: " + bank.getBalance());
				//int balance = bank.getBalance();

				try {
					Thread.sleep(waitingTime);
				} catch (Exception e) {
				}

				//bank.account = balance + amount;
				bank.transfer(amount);
				System.out.println("\t" + name + ": I deposited " + amount + " new balance: " + bank.account);


			}
			System.out.println("Customer " + name + " finished");
		}
	}

	static class UpdateStatus extends Thread {
		@Override
		public void run() {
			super.run();
			while (true) {
				if (!a.isAlive() && !b.isAlive() && !c.isAlive() && !d.isAlive()) {
					System.out.println("==============================================");
					System.out.println("Final balance: " + bank.getBalance());
					t2 = System.currentTimeMillis();
					int tSeconds = (int) (t2 - t1) / (1000);
					System.out.println("Seconds: " + tSeconds);
					System.out.println("==============================================");

					break;
				}
				try {
					Thread.sleep(100);
				} catch (Exception e) {
				}
			}


		}
	}
}