public class BookingDesk {
    private int freeSeats;

    public BookingDesk(int freeSeats) {
        if (freeSeats < 0) {
            throw new IllegalArgumentException("Количество мест не может быть отрицательным.");
        }
        this.freeSeats = freeSeats;
    }

    public int getFreeSeats() {
        return freeSeats;
    }

    public void reserve(int count) throws NotEnoughSeatsException {
        if (count <= 0) {
            throw new IllegalArgumentException("Количество мест должно быть положительным.");
        }
        if (count > freeSeats) {
            throw new NotEnoughSeatsException("Недостаточно свободных мест.");
        }
        freeSeats -= count;
    }
}
