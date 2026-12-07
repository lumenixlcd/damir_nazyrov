public class Main {
    public static int makeCalls(CallCapable[] phones) {
        int count = 0;
        for (CallCapable phone : phones) {
            if (phone.call()) {
                count++;
            }
        }
        return count;
    }

    public static int makePhotos(PhotoCapable[] phones) {
        int count = 0;
        for (PhotoCapable phone : phones) {
            if (phone.takePhoto()) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        BasicPhone basic = new BasicPhone("Basic", 35);
        EcoPhone eco = new EcoPhone("Eco", 20);

        basic.printInfo();
        eco.printInfo();

        Phone phone = basic;
        CallCapable caller = basic;
        PhotoCapable camera = basic;

        System.out.println("Звонок: " + caller.call());
        System.out.println("Фото: " + camera.takePhoto());
        System.out.println("Заряд: " + phone.getBattery());

        CallCapable[] calls = {basic, eco};
        PhotoCapable[] photos = {basic, eco};

        System.out.println("Успешных звонков: " + makeCalls(calls));
        System.out.println("Успешных фото: " + makePhotos(photos));
        basic.printInfo();
        eco.printInfo();

        while (basic.takePhoto()) {
            System.out.println("Фото сделано");
        }
        int before = basic.getBattery();
        System.out.println("Фото: " + basic.takePhoto());
        System.out.println("Заряд не изменился: " + (before == basic.getBattery()));

        while (eco.call()) {
            System.out.println("Звонок выполнен");
        }
        before = eco.getBattery();
        System.out.println("Звонок: " + eco.call());
        System.out.println("Заряд не изменился: " + (before == eco.getBattery()));

        basic.charge(30);
        eco.charge(30);
        System.out.println("Звонков после зарядки: " + makeCalls(calls));
        System.out.println("Фото после зарядки: " + makePhotos(photos));

        basic.charge(150);
        eco.charge(150);
        basic.printInfo();
        eco.printInfo();
    }
}
