package dk.sune;

public class Bank {

        int account;


        void transfer(int amount){
                account += amount;
        }
        int getBalance(){
                return account;
        }

}
