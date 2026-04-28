import java.util.*;

// -------------------- INTERFACES --------------------
interface BookingOperations {
    void makeBooking(int guestId, String roomType, int checkIn, int checkOut, int advance);
    void cancelBooking(int bookingId);
    void extendStay(int bookingId, int newCheckout);
    void viewBill(int bookingId);
}

interface BillingOperations {
    int calculateCost(int days, int rate);
    void addExtra(int bookingId, int amount);
    void applyDiscount(int bookingId, int percent);
}

// -------------------- BASE CLASS --------------------
class Person {
    protected int id;
    protected String name;
}

// -------------------- GUEST --------------------
class Guest extends Person {
    private String phone;

    public Guest(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }
}

// -------------------- MANAGER --------------------
class Manager extends Person {
    public Manager(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void resolveConflict() {
        System.out.println("⚠️ Manager resolving double booking conflict...");
    }
}

// -------------------- ROOM --------------------
class Room {
    private int roomNumber;
    private String roomType;
    private int price;
    private boolean isBooked;

    public Room(int roomNumber, String roomType, int price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType.toLowerCase();
        this.price = price;
        this.isBooked = false;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getRoomType() { return roomType; }
    public int getPrice() { return price; }
    public boolean isBooked() { return isBooked; }

    public void updateStatus(boolean status) {
        this.isBooked = status;
    }
}

// -------------------- BOOKING --------------------
class Booking {
    int bookingId;
    int guestId;
    int roomNumber;
    int checkIn;
    int checkOut;
    int totalCost;
    int extras = 0;

    public Booking(int bookingId, int guestId, int roomNumber, int checkIn, int checkOut) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
}

// -------------------- HOTEL --------------------
class Hotel implements BookingOperations, BillingOperations {

    private ArrayList<Room> rooms = new ArrayList<>();
    private HashMap<Integer, Booking> bookings = new HashMap<>();
    private int bookingCounter = 1;
    private Manager manager = new Manager(1, "Admin");

    // -------------------- ROOM METHODS --------------------
    public void addRoom(int num, String type, int price) {
        rooms.add(new Room(num, type, price));
    }

    public void viewOccupancy() {
        for (Room r : rooms) {
            System.out.println("Room " + r.getRoomNumber() +
                    " | Type: " + r.getRoomType() +
                    " | Booked: " + r.isBooked());
        }
    }

    public Room isAvailable(String type) {
        for (Room r : rooms) {
            if (r.getRoomType().equalsIgnoreCase(type) && !r.isBooked()) {
                return r;
            }
        }
        return null;
    }

    // -------------------- BOOKING --------------------
    @Override
    public void makeBooking(int guestId, String type, int checkIn, int checkOut, int advance) {

        Room room = isAvailable(type);

        // Alternate flow
        if (room == null) {
            System.out.println("No room available in selected type.");
            System.out.println("Trying alternate room...");

            if (type.equalsIgnoreCase("lux")) {
                room = isAvailable("premium");
            } else {
                room = isAvailable("lux");
            }

            if (room == null) {
                System.out.println("❌ No rooms available.");
                return;
            }
        }

        // Exception: double booking
        if (room.isBooked()) {
            manager.resolveConflict();
            return;
        }

        // Payment failure
        if (advance <= 0) {
            System.out.println("❌ Payment failed (timeout > 30 mins)");
            return;
        }

        room.updateStatus(true);

        Booking b = new Booking(bookingCounter++, guestId,
                room.getRoomNumber(), checkIn, checkOut);

        int days = checkOut - checkIn;
        b.totalCost = calculateCost(days, room.getPrice()) - advance;

        bookings.put(b.bookingId, b);

        System.out.println("✅ Booking successful. ID: " + b.bookingId);
    }

    // -------------------- CANCEL --------------------
    @Override
    public void cancelBooking(int bookingId) {
        if (!bookings.containsKey(bookingId)) {
            System.out.println("❌ Booking ID not found");
            return;
        }

        Booking b = bookings.get(bookingId);

        for (Room r : rooms) {
            if (r.getRoomNumber() == b.roomNumber) {
                r.updateStatus(false);
            }
        }

        bookings.remove(bookingId);
        System.out.println("Booking cancelled.");
    }

    // -------------------- EXTEND --------------------
    @Override
    public void extendStay(int bookingId, int newCheckout) {
        Booking b = bookings.get(bookingId);

        if (b == null) {
            System.out.println("❌ Booking not found");
            return;
        }

        b.checkOut = newCheckout;
        System.out.println("Stay extended till " + newCheckout);
    }

    // -------------------- BILL --------------------
    @Override
    public void viewBill(int bookingId) {
        Booking b = bookings.get(bookingId);

        if (b == null) {
            System.out.println("❌ Booking not found");
            return;
        }

        System.out.println("Booking ID: " + b.bookingId);
        System.out.println("Room: " + b.roomNumber);
        System.out.println("Total Cost: " + (b.totalCost + b.extras));
    }

    // -------------------- BILLING --------------------
    @Override
    public int calculateCost(int days, int rate) {
        return days * rate;
    }

    @Override
    public void addExtra(int bookingId, int amount) {
        Booking b = bookings.get(bookingId);
        if (b != null) {
            b.extras += amount;
        }
    }

    @Override
    public void applyDiscount(int bookingId, int percent) {
        Booking b = bookings.get(bookingId);
        if (b != null) {
            b.totalCost -= (b.totalCost * percent) / 100;
        }
    }
}

// -------------------- MAIN --------------------
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {
            System.out.println("\n1.Add Room\n2.Book\n3.Cancel\n4.Extend\n5.Bill\n6.View Rooms");
            System.out.println("Enter choice:");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.println("Enter Room Number:");
                    int rno = sc.nextInt();

                    System.out.println("Enter Room Type (lux/premium):");
                    String type = sc.next();

                    System.out.println("Enter Room Price:");
                    int price = sc.nextInt();

                    hotel.addRoom(rno, type, price);
                    break;

                case 2:
                    System.out.println("Enter Guest ID:");
                    int gid = sc.nextInt();

                    System.out.println("Enter Room Type (lux/premium):");
                    String rtype = sc.next();

                    System.out.println("Enter Check-In Date:");
                    int cin = sc.nextInt();

                    System.out.println("Enter Check-Out Date:");
                    int cout = sc.nextInt();

                    System.out.println("Enter Advance Payment:");
                    int adv = sc.nextInt();

                    hotel.makeBooking(gid, rtype, cin, cout, adv);
                    break;

                case 3:
                    System.out.println("Enter Booking ID:");
                    hotel.cancelBooking(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Enter Booking ID:");
                    int bid = sc.nextInt();

                    System.out.println("Enter New Checkout Date:");
                    int newDate = sc.nextInt();

                    hotel.extendStay(bid, newDate);
                    break;

                case 5:
                    System.out.println("Enter Booking ID:");
                    hotel.viewBill(sc.nextInt());
                    break;

                case 6:
                    hotel.viewOccupancy();
                    break;
            }
        }
    }
}