public class Menu {
    private Pizza[] pizzaer = new Pizza[30];

    public Menu() {
        pizzaer[0] = new Pizza(1, "Margherita");
        pizzaer[1] = new Pizza(2, "Vesuvio");
        pizzaer[2] = new Pizza(3, "Capricciosa");
        pizzaer[3] = new Pizza(4, "Quattro Stagioni");
        pizzaer[4] = new Pizza(5, "Hawaii");
        pizzaer[5] = new Pizza(6, "Pepperoni");
        pizzaer[6] = new Pizza(7, "Vegetar");
        pizzaer[7] = new Pizza(8, "Diavola");
        pizzaer[8] = new Pizza(9, "Calzone");
        pizzaer[9] = new Pizza(10, "Quattro Formaggi");
        pizzaer[10] = new Pizza(11, "Napoli");
        pizzaer[11] = new Pizza(12, "Tonno");
        pizzaer[12] = new Pizza(13, "Prosciutto");
        pizzaer[13] = new Pizza(14, "Salame");
        pizzaer[14] = new Pizza(15, "Pollo");
        pizzaer[15] = new Pizza(16, "BBQ Chicken");
        pizzaer[16] = new Pizza(17, "Mexicana");
        pizzaer[17] = new Pizza(18, "Kebab Pizza");
        pizzaer[18] = new Pizza(19, "Bacon Pizza");
        pizzaer[19] = new Pizza(20, "Spinaci");
        pizzaer[20] = new Pizza(21, "Funghi");
        pizzaer[21] = new Pizza(22, "Carbonara");
        pizzaer[22] = new Pizza(23, "Marinara");
        pizzaer[23] = new Pizza(24, "Roma");
        pizzaer[24] = new Pizza(25, "Parma");
        pizzaer[25] = new Pizza(26, "Tricolore");
        pizzaer[26] = new Pizza(27, "Gorgonzola");
        pizzaer[27] = new Pizza(28, "Siciliana");
        pizzaer[28] = new Pizza(29, "Pugliese");
        pizzaer[29] = new Pizza(30, "Chefens Special");
    }

    public void visMenu() {
        System.out.println("\n--- MENU ---");
        for (Pizza p : pizzaer) {
            System.out.println(p);
        }
    }

    public Pizza getPizza(int index) {
        return pizzaer[index];
    }
}