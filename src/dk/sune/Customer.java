package dk.sune;

class Customer implements Runnable {
    private int amount;
    private int waitingTime;
    private String name;
    private int noOfTransactions;
    private Bank bank;

    public Customer(int amount, int waitingTime, String name, int noOfTransactions, Bank bank) {
        this.name = name;
        this.amount = amount;
        this.waitingTime = waitingTime;
        this.noOfTransactions = noOfTransactions;
        this.bank = bank;
    }

    public void run() {
        for (int i = 0; i < noOfTransactions; i++) {
            //
            System.out.println("Customer " + name + " Transaction no. " + (1 + i) +
                    " : Balance: " + bank.getBalance());

            //int tempbalance = bank.getBalance();

            sleep(waitingTime);

            //bank.account = tempbalance + amount;
            bank.transfer(amount);
            System.out.println("\t" + name + ": I deposited " + amount + " new balance: " + bank.account);


        }
        System.out.println("Customer " + name + " finished");
    }

    void sleep(int millis){
        try {
            Thread.sleep(millis);
        } catch (Exception e) {
        }
    }
}
