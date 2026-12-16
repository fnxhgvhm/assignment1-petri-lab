public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        // normal
        Microbe a = new Microbe("a", "x", 50, 1.0);
        a.eat(10);
        check("1. eat", a.getEnergy() == 60);

        Microbe b = new Microbe("b", "x", 50, 1.0);
        b.live();
        check("2. live", b.getEnergy() == 47);

        Microbe c = new Microbe("c", "x", 90, 1.0);
        c.divide();
        check("3. divide", c.getEnergy() == 45);

        PetriDish dish = new PetriDish("test", 5);
        dish.add(new Microbe("d", "x", 50, 1.0));
        dish.add(new Microbe("e", "x", 50, 1.0));
        check("4. add two", dish.getCount() == 2);

        // boundary
        Microbe f = new Microbe("f", "x", 95, 1.0);
        f.eat(50);
        check("5. max energy", f.getEnergy() == 100);

        Microbe g = new Microbe("g", "x", 3, 1.0);
        g.live();
        check("6. zero energy", g.isAlive() == false);

        Microbe h = new Microbe("h", "x", 79, 1.0);
        check("7. divide at 79", h.canDivide() == false);

        PetriDish small = new PetriDish("small", 1);
        small.add(a);
        check("8. full dish", small.add(b) == false);

        // invalid
        Microbe k = new Microbe("k", "x", 404, 1.0);
        check("9. energy 404", k.getEnergy() == 50);

        Microbe m = new Microbe("m", "x", 50, -67);
        check("10. size -67", m.getSize() == 1.0);

        check("11. add null", dish.add(null) == false);

        check("12. get -5", dish.get(-5) == null);

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}