import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.UUID;

class Flight {
    int id;
    String from, to;
    double price;

    Flight(int id, String from, String to, double price) {
        this.id = id;
        this.from = from;
        this.to = to;
        this.price = price;
    }
}

class Ticket {
    String ticketId;
    String passenger;
    Flight flight;

    Ticket(String passenger, Flight flight) {
        this.ticketId = UUID.randomUUID().toString().substring(0, 8);
        this.passenger = passenger;
        this.flight = flight;
    }
}

public class FlightBookingUI extends JFrame {

    ArrayList<Flight> flights = new ArrayList<>();
    ArrayList<Ticket> tickets = new ArrayList<>();

    JTextArea displayArea;
    JTextField flightIdField, nameField, cancelField;

    public FlightBookingUI() {
        setTitle("Flight Ticket Booking System");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Sample flights
        flights.add(new Flight(101, "Delhi", "Mumbai", 5500));
        flights.add(new Flight(102, "Bangalore", "Chennai", 3500));
        flights.add(new Flight(103, "Delhi", "Goa", 6500));

        // Top Panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 4, 10, 10));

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

        // Center Display
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(new JLabel("Ticket ID to Cancel:"));
        bottomPanel.add(cancelField);
        JButton confirmCancel = new JButton("Confirm Cancel");
        bottomPanel.add(confirmCancel);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button Actions
        viewBtn.addActionListener(e -> viewFlights());
        bookBtn.addActionListener(e -> bookTicket());
        ticketsBtn.addActionListener(e -> viewTickets());
        confirmCancel.addActionListener(e -> cancelTicket());

        setVisible(true);
    }

    void viewFlights() {
        displayArea.setText("AVAILABLE FLIGHTS\n\n");
        for (Flight f : flights) {
            displayArea.append(
                    "ID: " + f.id + " | " + f.from + " -> " + f.to + " | ₹" + f.price + "\n"
            );
        }
    }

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
                if (f.id == id) selected = f;
            }

            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Invalid Flight ID!");
                return;
            }

            Ticket t = new Ticket(name, selected);
            tickets.add(t);

            JOptionPane.showMessageDialog(this,
                    "Ticket Booked!\nTicket ID: " + t.ticketId);

            flightIdField.setText("");
            nameField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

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
                            " | " + t.flight.from + " -> " + t.flight.to + "\n"
            );
        }
    }

    void cancelTicket() {
        String id = cancelField.getText();
        Ticket remove = null;

        for (Ticket t : tickets) {
            if (t.ticketId.equals(id)) remove = t;
        }

        if (remove != null) {
            tickets.remove(remove);
            JOptionPane.showMessageDialog(this, "Ticket Cancelled!");
        } else {
            JOptionPane.showMessageDialog(this, "Ticket not found!");
        }

        cancelField.setText("");
    }

    public static void main(String[] args) {
        new FlightBookingUI();
    }
}
