public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Milk");
        products[0].setCategory("Food");
        products[0].setPrice(450);

        products[1] = new Product("Bread", "Food",200);

        products[2] = new Product();
        products[2].setName("Car");
        products[2].setCategory("Toy");
        products[2].setPrice(1500);

        products[3] = new Product("Doll", "Toy",1500);

        products[4] = new Product("Jam", "Food",4200);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }

    }
}