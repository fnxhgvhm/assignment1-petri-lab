public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }
        if (capacity >= 1 && capacity <= 100) {
            slots = new Microbe[capacity];
        } else {
            slots = new Microbe[10];
        }
    }

    public String getLabel() {
        return label;
    }
    public int getCount() {
        return count;
    }
    public int getTickNumber() {
        return tickNumber;
    }
    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }
    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int countAlive() {
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                alive++;
            }
        }
        return alive;
    }
    public double averageEnergy() {
        if (countAlive() == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum = sum + slots[i].getEnergy();
            }
        }
        return sum / countAlive();
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }
        return best;
    }

    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }
        int born = 0;
        for (int i = 0; i < before; i++) {
            Microbe babyk = slots[i].divide();
            if (add(babyk)) {
                born++;
            }
        }
        return born;
    }
    public int removeDead() {
        int kept = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[kept] = slots[i];
                kept++;
            }
        }
        for (int i = kept; i < count; i++) {
            slots[i] = null;
        }
        int removed = count - kept;
        count = kept;
        return removed;
    }

    public void printReport() {
        System.out.println("=== " + label + " ===");
        System.out.println("day: " + tickNumber);
        System.out.println("alive: " + countAlive());
        System.out.println("count: " + count + " / " + slots.length);
        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    public String toString() {
        return label + " " + count + " / " + slots.length + " alive " + countAlive() + " average " + String.format("%.1f", averageEnergy());
    }

}
