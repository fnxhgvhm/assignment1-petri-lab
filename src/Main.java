public class Main {
    public static void main (String[] args) {
        PetriDish dish = new PetriDish("Lab", 20);

        dish.add(new Microbe("Altynbek", "GOAT", 100, 5.0));
        dish.add(new Microbe("Dimash", "kabanchik", 30, 10.0));
        dish.add(new Microbe("Bexsultan", "GOAT", 80, 6.0));
        dish.add(new Microbe("Alibi","GOAT", 90, 2.0));
        dish.add(new Microbe("Zhanel", "GOAT", 50, 1.0));

        System.out.println(new Microbe("", "error", 404, -67));

        for (int day = 1; day <= 10; day++) {
            if (day <= 3) {
                dish.feedAll(10);
            }
            dish.tick();
            dish.printReport();
        }

        System.out.println("removed: " + dish.removeDead());
        System.out.println(dish);
        System.out.println("strongest: "+ dish.strongest());
        System.out.println("average energy: " + dish.averageEnergy());
    }
}