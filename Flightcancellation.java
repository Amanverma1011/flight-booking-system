
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.UUID;

/* ===================== FLIGHT MODEL ===================== */
class Flight {
    int id;
    String from, to;
    double basePrice;
    int seats;

    Flight(int id, String from, String to, double basePrice, int seats) {
        this.id = id;
        this.from = from;
        this.to = to;
        this.basePrice = basePrice;
        this.seats = seats;
    }

    double getDynamicPrice() {
        return basePrice + (10 * (50 - seats));
    }
}

/* ===================== TICKET MODEL ===================== */
class Ticket {
    String ticketId;
    String passenger;
    Flight flight;
    double finalPrice;

    Ticket(String passenger, Flight flight) {
        this.ticketId = UUID.randomUUID().toString().substring(0, 8);
        this.passenger = passenger;
        this.flight = flight;
        this.finalPrice = flight.getDynamicPrice();
    }
}

/* ===================== MAIN UI ===================== */
public class FlightBookingUI extends JFrame {

    ArrayList<Flight> flights = new ArrayList<>();
    ArrayList<Ticket> tickets = new ArrayList<>();

    JTextArea displayArea;
    JTextField flightIdField, nameField, cancelField;

    public FlightBookingUI() {

        setTitle("Advanced Flight Booking System");
        setSize(750, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        /* ----------- SAMPLE FLIGHTS ----------- */
        flights.add(new Flight(101, "Delhi", "Mumbai", 5500, 50));
        flights.add(new Flight(102, "Bangalore", "Chennai", 3500, 40));
        flights.add(new Flight(103, "Delhi", "Goa", 6500, 30));

        /* ----------- TOP PANEL ----------- */
        JPanel topPanel = new JPanel(new GridLayout(2, 4, 10, 10));

        flightIdField = new JTextField();
        nameField = new JTextField();
        cancelField = new JTextField();

        JButton viewBtn = new JButton("View Flights");
        JButton bookBtn = new JButton("Book Ticket");
        JButton ticketsBtn = new JButton("View Tickets");
        JButton cancelBtn = new JButton("Cancel Ticket");

        topPanel.add(new JLabel("Flight ID"));
        topPanel.add(flightIdField);
        topPanel.add(new JLabel("Passenger Name"));
        topPanel.add(nameField);

        topPanel.add(viewBtn);
        topPanel.add(bookBtn);
        topPanel.add(ticketsBtn);
        topPanel.add(cancelBtn);

        add(topPanel, BorderLayout.NORTH);

        /* ----------- CENTER DISPLAY ----------- */
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        /* ----------- BOTTOM PANEL ----------- */
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(new JLabel("Ticket ID to Cancel:"));
        bottomPanel.add(cancelField);
        JButton confirmCancel = new JButton("Confirm Cancel");
        bottomPanel.add(confirmCancel);
        add(bottomPanel, BorderLayout.SOUTH);

        /* ----------- BUTTON ACTIONS ----------- */
        viewBtn.addActionListener(e -> viewFlights());
        bookBtn.addActionListener(e -> bookTicket());
        ticketsBtn.addActionListener(e -> viewTickets());
        confirmCancel.addActionListener(e -> cancelTicket());

        setVisible(true);
    }

    /* ===================== VIEW FLIGHTS ===================== */
    void viewFlights() {
        displayArea.setText("AVAILABLE FLIGHTS\n\n");
        for (Flight f : flights) {
            displayArea.append(
                    "ID: " + f.id +
                            " | " + f.from + " → " + f.to +
                            " | Seats: " + f.seats +
                            " | Price: ₹" + f.getDynamicPrice() + "\n"
            );
        }
    }

    /* ===================== BOOK TICKET ===================== */
    void bookTicket() {
        try {
            int id = Integer.parseInt(flightIdField.getText());
            String name = nameField.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter passenger name!");
                return;
            }

            Flight selected = null;
            for (Flight f : flights) {
                if (f.id == id) {
                    selected = f;
                    break;
                }
            }

            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Invalid Flight ID!");
                return;
            }

            if (selected.seats <= 0) {
                JOptionPane.showMessageDialog(this, "No seats available!");
                return;
            }

            selected.seats--;
            Ticket t = new Ticket(name, selected);
            tickets.add(t);

            JOptionPane.showMessageDialog(this,
                    "Ticket Booked Successfully!\n\n" +
                            "Ticket ID: " + t.ticketId +
                            "\nRoute: " + selected.from + " → " + selected.to +
                            "\nPrice: ₹" + t.finalPrice);

            flightIdField.setText("");
            nameField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    /* ===================== VIEW TICKETS ===================== */
    void viewTickets() {
        displayArea.setText("BOOKED TICKETS\n\n");

        if (tickets.isEmpty()) {
            displayArea.append("No tickets booked yet.");
            return;
        }

        for (Ticket t : tickets) {
            displayArea.append(
                    "Ticket ID: " + t.ticketId +
                            " | Name: " + t.passenger +
                            " | " + t.flight.from + " → " + t.flight.to +
                            " | ₹" + t.finalPrice + "\n"
            );
        }
    }

    /* ===================== CANCEL TICKET ===================== */
    void cancelTicket() {
        String id = cancelField.getText();
        Ticket remove = null;

        for (Ticket t : tickets) {
            if (t.ticketId.equals(id)) {
                remove = t;
                break;
            }
        }

        if (remove != null) {
            remove.flight.seats++; // restore seat
            tickets.remove(remove);
            JOptionPane.showMessageDialog(this, "Ticket Cancelled Successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Ticket not found!");
        }

        cancelField.setText("");
    }

    public static void main(String[] args) {
        new FlightBookingUI();
    }
}
