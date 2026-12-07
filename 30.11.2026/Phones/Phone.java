public abstract class Phone {
    private String model;
    private int battery;

    public Phone(String model, int battery) {
        this.model = model;
        this.battery = Math.max(0, Math.min(100, battery));
    }

    public int getBattery() {
        return battery;
    }

    public void charge(int amount) {
        if (amount > 0) {
            battery += Math.min(amount, 100 - battery);
        }
    }

    protected boolean spendBattery(int amount) {
        if (amount > 0 && battery >= amount) {
            battery -= amount;
            return true;
        }
        return false;
    }

    public void printInfo() {
        System.out.println("Модель: " + model);
        describe();
        System.out.println("Заряд: " + battery + "%");
    }

    public abstract void describe();
}
