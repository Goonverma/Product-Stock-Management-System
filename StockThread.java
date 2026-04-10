class StockThread extends Thread {

    public void run() {

        System.out.println("\nThread started: Checking stock...");
        try {
            Thread.sleep(2000);
        } catch(Exception e) {
            System.out.println("Thread error");
        }

        System.out.println("Thread finished.\n");
    }
}