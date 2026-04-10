import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    public static void main(String args[]) {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StockManager manager = new StockManager();

        while(true) {

            try {

                System.out.println("\n1 Add Product");
                System.out.println("2 View Product");
                System.out.println("3 Update Stock");
                System.out.println("4 Delete Product");
                System.out.println("5 Run Thread (Check Stock)");
                System.out.println("6 Exit");

                System.out.print("Enter choice: ");
                int ch = Integer.parseInt(br.readLine());

                switch(ch) {

                    case 1:

                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(br.readLine());

                        System.out.print("Enter Name: ");
                        String name = br.readLine();

                        System.out.print("Enter Quantity: ");
                        int qty = Integer.parseInt(br.readLine());

                        manager.addProduct(id, name, qty);
                        break;

                    case 2:
                        manager.viewProduct();
                        break;

                    case 3:

                        System.out.print("Enter ID: ");
                        int uid = Integer.parseInt(br.readLine());

                        System.out.print("Enter Quantity: ");
                        int uqty = Integer.parseInt(br.readLine());

                        manager.updateStock(uid, uqty);
                        break;

                    case 4:

                        System.out.print("Enter ID: ");
                        int did = Integer.parseInt(br.readLine());

                        manager.deleteProduct(did);
                        break;

                    case 5:

                        StockThread t = new StockThread();
                        t.start();
                        break;

                    case 6:
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
                }

            } catch(Exception e) {
                System.out.println("Invalid input");
            }
        }
    }
}