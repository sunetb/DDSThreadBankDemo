package dk.sune;


public class Main {

	static int TRANSACTIONS_PER_CUSTOMER = 3;
	static Bank bank = new Bank();

	static long t1;
	static long t2;
	static Thread a, b, c, d;

	public static void main(String[] args) {
		t1 = System.currentTimeMillis();

		a = new Thread(new Customer(10, 1, "A", TRANSACTIONS_PER_CUSTOMER, bank));
		a.start();
		b = new Thread(new Customer(-10, 3, "B", TRANSACTIONS_PER_CUSTOMER, bank));
		b.start();
		c = new Thread(new Customer(1, 2, "C", TRANSACTIONS_PER_CUSTOMER, bank));
		c.start();
		d = new Thread(new Customer(-1, 5, "D", TRANSACTIONS_PER_CUSTOMER, bank));
		d.start();

		new UpdateStatus().run();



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
				//sleep(100);

			}


		}
		void sleep(int millis){
			try {
				Thread.sleep(millis);
			} catch (Exception e) {
			}
		}
	}

	}

