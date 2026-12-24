public class Bus {

    private String busNumber;
    private Seat[][] seats;

    public Bus() {
        this("DEFAULT", 2);
    }

    public Bus(String busNumber, int rows) {
        this.busNumber = busNumber;
        seats = new Seat[rows][4];

        int number = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < 4; j++) {
                seats[i][j] = new Seat(number);
                number++;
            }
        }
    }

    public void displaySeats() {
        for (int i = 0; i < seats.length; i++) {
            System.out.print("Row " + (i + 1) + ": ");

            for (int j = 0; j < 4; j++) {
                if (j == 2) {
                    System.out.print("|| ");
                }

                int num = seats[i][j].getSeatNumber();
                char status;
                if (seats[i][j].isReserved()) {
                    status = 'X';
                } else {
                    status = 'O';
                }

                System.out.printf("%02d:%c ", num, status);
            }
            System.out.println();
        }
    }

    public void reserveSeat(int seatNumber) {
        boolean found = false;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < 4; j++) {
                if (seats[i][j].getSeatNumber() == seatNumber) {
                    found = true;
                    if (seats[i][j].reserve()) {
                        System.out.println("Reserving Seat " + seatNumber + ": Successful");
                    } else {
                        System.out.println("Reserving Seat " + seatNumber + ": Already Reserved");
                    }
                }
            }
        }

        if (!found) {
            System.out.println("Reserving Seat " + seatNumber + ": Invalid Seat Number");
        }
    }

    public int countAvailableSeats() {
        int count = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < 4; j++) {
                if (!seats[i][j].isReserved()) {
                    count++;
                }
            }
        }

        return count;
    }
}