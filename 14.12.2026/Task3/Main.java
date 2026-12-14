public class Main {
    public static void main(String[] args) {
        BookingDesk desk = new BookingDesk(5);
        int[] requests = {2, 10, -1, 3};

        for (int count : requests) {
            System.out.println("Запрошено мест: " + count);
            try {
                desk.reserve(count);
                System.out.println("Бронирование успешно.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (NotEnoughSeatsException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Запрос обработан");
            }
            System.out.println("Осталось мест: " + desk.getFreeSeats());
            System.out.println();
        }
    }
}
