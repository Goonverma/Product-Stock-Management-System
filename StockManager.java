class StockManager {

    Product products[] = new Product[100];
    int count = 0;

    void addProduct(int id, String name, int qty) {

        products[count] = new Product(id, name, qty);
        count++;

        System.out.println("Product added successfully");
    }

    void viewProduct() {

        if(count == 0) {
            System.out.println("No products available");
            return;
        }

        for(int i = 0; i < count; i++) {
            products[i].display();
        }
    }

    void updateStock(int id, int qty) {

        for(int i = 0; i < count; i++) {

            if(products[i].id == id) {
                products[i].quantity = qty;
                System.out.println("Stock updated");
                return;
            }
        }

        System.out.println("Product not found");
    }

    void deleteProduct(int id) {

        for(int i = 0; i < count; i++) {

            if(products[i].id == id) {

                for(int j = i; j < count - 1; j++) {
                    products[j] = products[j + 1];
                }

                count--;

                System.out.println("Product deleted");
                return;
            }
        }

        System.out.println("Product not found");
    }
}