class Chef extends Thread {
    private String name;
    private String dish;

    Chef(String name, String dish) {
        this.name = name;
        this.dish = dish;
    }

    @Override
    public void run() {
        System.out.println(name + "started cooking " + dish);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(name + " was interrupted !!");
        }
        System.out.println(name + " finished cooking " + dish);
    }

    public static void main(String[] args) throws InterruptedException {
        Chef chef1 = new Chef("Ravi", "Paneer");
        Chef chef2 = new Chef("Anil", "Dosa");

        chef1.start();
        chef2.start();

        chef1.join();
        chef2.join();
        System.out.println("\n=== All dishes are ready === ");
    }
}