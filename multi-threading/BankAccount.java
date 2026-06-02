class BankAccount {
    private int balance = 1000;

    public synchronized void withdraw(String personName, int amount) {
        System.out.println(personName + " wants to withdraw Rs. " + amount + " | Balance before: Rs. " + balance);
        if (balance >= amount) {
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance -= amount;
            System.out.println(personName + " withdrew Rs." + amount + " | Balance after: Rs." + balance);
        } else {
            System.out.println(personName + " -- Failed! Not enough balance. Current: Rs." + balance);
        }
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=========");
        BankAccount account = new BankAccount();

        Thread person1 = new Thread(() -> account.withdraw("Raj", 1400));
        Thread person2 = new Thread(() -> account.withdraw("Meena", 700));

        person1.start();
        person2.start();

        person1.join();
        person2.join();

        System.out.println("\n Final Balance Rs." + account.getBalance());
    }
}