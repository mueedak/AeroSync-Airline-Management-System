
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class AMS_GUI
{
    // ==========================
    // EXE PATH
    // ==========================

    static String EXE_PATH = "AMS Project.exe";


    static String PROJECT_FOLDER = "C:\\\\Users\\\\lenovo\\\\Desktop\\\\AMS Project\\\\AMS Project\\\\AMS Project";
    static Process process;
    static PrintWriter toExe;
    static BufferedReader fromExe;

    static String currentPassengerName = "";
    static String currentPassengerEmail = "";
    static String currentPassengerPhone = "";
    static String currentPassengerAge = "";
    static String currentPassengerPassword = "";

    static JFrame frame = new JFrame("HAM Airlines");

    // Colors
    static Color BG         = new Color(11, 15, 30);
    static Color PANEL_BLUE = new Color(20, 40, 90);
    static Color PANEL_GREEN= new Color(15, 50, 30);
    static Color BLUE       = new Color(30, 90, 200);
    static Color GREEN      = new Color(23, 138, 80);
    static Color RED        = new Color(180, 50, 50);
    static Color GREY       = new Color(80, 80, 100);
    static Color GOLD       = new Color(218, 168, 50);
    static Color TEXT_DIM   = new Color(180, 180, 200);
    static Color INPUT_BG   = new Color(30, 35, 55);
    static Color INPUT_BOR  = new Color(70, 80, 110);

    // ==========================
    // MAIN
    // ==========================

    public static void main(String[] args)
    {
        frame.setSize(800, 600);

        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setResizable(true);  // Enable resizing
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(BG);
  
        // startExe();
        homeScreen();
        frame.setVisible(true);
    }

    // ==========================
    // START EXE
    // ==========================

    static void startExe()
    {
        try
        {
            File exeFile = new File(EXE_PATH);
            process = new ProcessBuilder(exeFile.getAbsolutePath()).start();
            toExe   = new PrintWriter(process.getOutputStream(), true);
            fromExe = new BufferedReader(new InputStreamReader(process.getInputStream()));
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(frame,
                "EXE NOT FOUND!\n\nPut Java file inside:\nAMS Project/AMS Project");
        }
    }

    // ==========================
    // SEND DATA TO EXE
    // ==========================

    static void send(String s)
    {
        if(toExe != null) { toExe.println(s); toExe.flush(); }
    }

    static void sendAll(String[] data)
    {
        try { for(String s : data) { send(s); Thread.sleep(200); } }
        catch(Exception e) {}
    }static void sendAll(String[] inputs, Runnable onDone) {
    new Thread(() -> {
        try {
            // Har baar naya process start karo
            process = Runtime.getRuntime().exec(EXE_PATH);
            toExe = new PrintWriter(
                new BufferedWriter(
                    new OutputStreamWriter(process.getOutputStream())
                ), true);

            // Thoda wait karo — exe start ho jaye
            Thread.sleep(300);

            //Sending Input
            for (String s : inputs) {
                if (toExe != null) toExe.println(s);
                Thread.sleep(150);
            }

            Thread.sleep(500);

            // Exe Close
            process.destroy();

        } catch (Exception e) {
            e.printStackTrace();
        }

        if (onDone != null) SwingUtilities.invokeLater(onDone);
    }).start();
}

    // ==========================
    // CLEAR FRAME
    // ==========================

    static void clear()
    {
        frame.getContentPane().removeAll();
        frame.repaint();
        frame.getContentPane().setBackground(BG);
    }

    // ==========================
    // HELPER: STYLED INPUT
    // ==========================

    static JTextField makeInput(String placeholder, int x, int y, int w)
    {
        JTextField tf = new JTextField(placeholder);
        tf.setBounds(x, y, w, 30);
        tf.setBackground(INPUT_BG);
        tf.setForeground(new Color(120, 130, 160));
        tf.setCaretColor(Color.WHITE);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(INPUT_BOR, 1),
            BorderFactory.createEmptyBorder(3, 8, 3, 8)));

        tf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if(tf.getText().equals(placeholder)) {
                    tf.setText(""); tf.setForeground(Color.WHITE);
                }
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(80, 130, 220), 1),
                    BorderFactory.createEmptyBorder(3, 8, 3, 8)));
            }
            public void focusLost(FocusEvent e) {
                if(tf.getText().isEmpty()) {
                    tf.setText(placeholder); tf.setForeground(new Color(120,130,160));
                }
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(INPUT_BOR, 1),
                    BorderFactory.createEmptyBorder(3, 8, 3, 8)));
            }
        });
        return tf;
    }

    // Password field version
    static JPasswordField makePassInput(String placeholder, int x, int y, int w)
    {
        JPasswordField pf = new JPasswordField();
        pf.setBounds(x, y, w, 30);
        pf.setBackground(INPUT_BG);
        pf.setForeground(Color.WHITE);
        pf.setCaretColor(Color.WHITE);
        pf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        pf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(INPUT_BOR, 1),
            BorderFactory.createEmptyBorder(3, 8, 3, 8)));
        pf.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                pf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(80, 130, 220), 1),
                    BorderFactory.createEmptyBorder(3, 8, 3, 8)));
            }
            public void focusLost(FocusEvent e) {
                pf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(INPUT_BOR, 1),
                    BorderFactory.createEmptyBorder(3, 8, 3, 8)));
            }
        });
        return pf;
    }

    // Small label
    static JLabel makeSmallLabel(String text, int x, int y, Color c)
    {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 250, 16);
        l.setForeground(c);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        return l;
    }

    // Panel title label
    static JLabel makePanelTitle(String text, int x, int y, Color c)
    {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 260, 28);
        l.setForeground(c);
        l.setFont(new Font("Segoe UI", Font.BOLD, 15));
        return l;
    }

    // Button
    static JButton makeBtn(String text, Color c, int x, int y, int w, int h)
    {
        JButton b = new JButton(text);
        b.setBounds(x, y, w, h);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // Outlined button
    static JButton makeOutlineBtn(String text, Color borderC, Color textC, int x, int y, int w, int h)
    {
        JButton b = new JButton(text);
        b.setBounds(x, y, w, h);
        b.setBackground(new Color(20, 25, 45));
        b.setForeground(textC);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(borderC, 1));
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // ==========================
    // BACKGROUND PANEL
    // ==========================

    static JPanel makePanel(int x, int y, int w, int h, Color bg, Color border)
    {
        JPanel p = new JPanel(null);
        p.setBounds(x, y, w, h);
        p.setBackground(bg);
        p.setBorder(BorderFactory.createLineBorder(border, 1));
        return p;
    }

    // ==========================
    // HOME SCREEN
    // ==========================

    static void homeScreen()
    {
        clear();
        frame.setSize(780, 580);
        frame.setLocationRelativeTo(null);

        // ---- TITLE ----
        JLabel title = new JLabel("  HAM AIRLINES", SwingConstants.CENTER);
        title.setBounds(0, 22, 780, 38);
        title.setForeground(GOLD);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        frame.add(title);

        JLabel sub = new JLabel("Fly Safe, Fly Better", SwingConstants.CENTER);
        sub.setBounds(0, 58, 780, 18);
        sub.setForeground(new Color(100, 105, 130));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        frame.add(sub);

        // ---- EXIT BUTTON (bottom center, always visible) ----
        JButton exitBtn = makeBtn("Exit", new Color(30, 33, 55), 315, 500, 150, 30);
        exitBtn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        exitBtn.setForeground(new Color(100, 105, 130));
        exitBtn.setBorder(BorderFactory.createLineBorder(new Color(60, 65, 90), 1));
        exitBtn.addActionListener(ev -> System.exit(0));
        frame.add(exitBtn);

        // ---- ADMIN PANEL (left) ----
        JPanel adminPanel = makePanel(55, 95, 310, 235, PANEL_BLUE, new Color(50, 90, 180));
        frame.add(adminPanel);

        JLabel adminTitle = makePanelTitle("  Admin Panel", 10, 10, new Color(110, 168, 255));
        adminPanel.add(adminTitle);

        JSeparator sep1 = new JSeparator();
        sep1.setBounds(10, 38, 290, 1);
        sep1.setForeground(new Color(50, 70, 130));
        adminPanel.add(sep1);

        JLabel uLabel = makeSmallLabel("Username", 10, 48, TEXT_DIM);
        adminPanel.add(uLabel);
        JTextField adminUser = makeInput("admin", 10, 65, 290);
        adminPanel.add(adminUser);

        JLabel pLabel = makeSmallLabel("Password", 10, 102, TEXT_DIM);
        adminPanel.add(pLabel);
        JPasswordField adminPass = makePassInput("password", 10, 119, 290);
        adminPanel.add(adminPass);

        JButton adminLoginBtn = makeBtn("Login to Admin Panel", BLUE, 10, 190, 290, 32);
        adminPanel.add(adminLoginBtn);

        // ---- PASSENGER PANEL (right) ----
        JPanel pasPanel = makePanel(415, 95, 310, 235, PANEL_GREEN, new Color(40, 120, 70));
        frame.add(pasPanel);

        JLabel pasTitle = makePanelTitle("  Passenger Panel", 10, 10, new Color(94, 207, 160));
        pasPanel.add(pasTitle);

        JSeparator sep2 = new JSeparator();
        sep2.setBounds(10, 38, 290, 1);
        sep2.setForeground(new Color(30, 80, 55));
        pasPanel.add(sep2);

        // ---- LOGIN FIELDS ----
        JLabel eLabel = makeSmallLabel("Email", 10, 48, TEXT_DIM);
        JTextField pasEmail = makeInput("passenger@email.com", 10, 65, 290);
        JLabel pLabel2 = makeSmallLabel("Password", 10, 102, TEXT_DIM);
        JPasswordField pasPass = makePassInput("password", 10, 119, 290);
        JButton pasLoginBtn = makeBtn("Login", GREEN, 10, 190, 135, 32);

        pasPanel.add(eLabel);
        pasPanel.add(pasEmail);
        pasPanel.add(pLabel2);
        pasPanel.add(pasPass);
        pasPanel.add(pasLoginBtn);

        // ---- CREATE ACCOUNT FIELDS (hidden by default) ----
        JLabel cName  = makeSmallLabel("Full Name", 10, 48, TEXT_DIM);
        JLabel cAge   = makeSmallLabel("Age", 155, 48, TEXT_DIM);
        JTextField tfName = makeInput("Full name", 10, 65, 135);
        JTextField tfAge  = makeInput("Age",       155, 65, 135);

        JLabel cEmail2   = makeSmallLabel("Email", 10, 102, TEXT_DIM);
        JTextField tfEmail2 = makeInput("Email address", 10, 119, 280);

        JLabel cPhone   = makeSmallLabel("Phone", 10, 157, TEXT_DIM);
        JTextField tfPhone = makeInput("Phone number", 10, 174, 280);

        JLabel cPass  = makeSmallLabel("Password", 10,  212, TEXT_DIM);
        JLabel cConf  = makeSmallLabel("Confirm",  155, 212, TEXT_DIM);
        JPasswordField tfCPass = makePassInput("password", 10,  229, 135);
        JPasswordField tfConf  = makePassInput("confirm",  155, 229, 135);

        JButton regBtn    = makeBtn("Register Account", GREEN, 10, 270, 290, 30);
        JButton backToLogin = makeOutlineBtn("< Back to Login",
            new Color(60, 160, 100), new Color(94, 207, 160), 10, 308, 290, 28);

        Component[] createComponents = {
            cName, cAge, tfName, tfAge,
            cEmail2, tfEmail2,
            cPhone, tfPhone,
            cPass, cConf, tfCPass, tfConf,
            regBtn, backToLogin
        };

        Component[] loginComponents = {
            eLabel, pasEmail, pLabel2, pasPass, pasLoginBtn
        };

        for(Component c : createComponents) {
            c.setVisible(false);
            pasPanel.add(c);
        }

        // Re-position login button
        

        JSeparator orSep = new JSeparator();
        orSep.setBounds(10, 232, 290, 1);
        orSep.setForeground(new Color(30, 80, 55));
        pasPanel.add(orSep);

        JButton createBtn = makeOutlineBtn("+ Create Account", new Color(60, 160, 100), new Color(94, 207, 160), 155, 190, 135, 32);
        pasPanel.add(createBtn);

        pasPanel.setBounds(415, 95, 310, 235);

        // ---- SHOW CREATE FORM ----
        createBtn.addActionListener(e -> {
            for(Component c : loginComponents) c.setVisible(false);
            pasLoginBtn.setVisible(false);
            orSep.setVisible(false);
            createBtn.setVisible(false);
            for(Component c : createComponents) c.setVisible(true);
            pasPanel.setBounds(415, 95, 310, 350);
            frame.setSize(780, 580);
            frame.setLocationRelativeTo(null);
            frame.revalidate();
            frame.repaint();
        });

        // ---- BACK TO LOGIN ----
        backToLogin.addActionListener(e -> {
            for(Component c : createComponents) c.setVisible(false);
            for(Component c : loginComponents) c.setVisible(true);
            pasLoginBtn.setVisible(true);
            orSep.setVisible(true);
            createBtn.setVisible(true);
            pasPanel.setBounds(415, 95, 310, 235);
            frame.setSize(780, 580);
            frame.setLocationRelativeTo(null);
            frame.revalidate();
            frame.repaint();
        });

        regBtn.addActionListener(e -> {
            String name  = tfName.getText().trim();
            String age   = tfAge.getText().trim();
            String email = tfEmail2.getText().trim();
            String phone = tfPhone.getText().trim();
            String pass  = new String(tfCPass.getPassword()).trim();
            String conf  = new String(tfConf.getPassword()).trim();

            if(name.isEmpty() || age.isEmpty() || email.isEmpty() ||
               phone.isEmpty() || pass.isEmpty() || conf.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields!");
                return;
            }
            if(!pass.equals(conf)) {
                JOptionPane.showMessageDialog(frame, "Passwords do not match!");
                return;
            }
            try {
               FileWriter fw = new FileWriter(PROJECT_FOLDER + "\\passengers.txt", true);
                fw.write(name + " " + email + " " + phone + " 0 " + age + " " + pass + "\n");
                fw.close();
                JOptionPane.showMessageDialog(frame, "Account Created! Please login.");
                homeScreen();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error saving account!");
            }
        });

        // ---- ADMIN LOGIN ACTION ----
        adminLoginBtn.addActionListener(e -> {
            String u = adminUser.getText().trim();
            String p = new String(adminPass.getPassword()).trim();
            if(u.equals("admin") && p.equals("admin123")) {
                JOptionPane.showMessageDialog(frame, "Login Successful!");
                adminPanel();
            } else {
                JOptionPane.showMessageDialog(frame, "Wrong Username or Password!");
            }
        });

        // ---- PASSENGER LOGIN ACTION ----
        pasLoginBtn.addActionListener(e -> {
            String email = pasEmail.getText().trim();
            String pass  = new String(pasPass.getPassword()).trim();
            if(email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter email and password!");
                return;
            }
            boolean found = false;
            try {
                BufferedReader br = new BufferedReader(new FileReader(PROJECT_FOLDER + "\\passengers.txt"));
                String line;
                while((line = br.readLine()) != null)
        {
                String[] arr = line.split(" ");

                if(arr.length >= 6 &&
                arr[1].trim().equals(email) &&
                arr[5].trim().equals(pass))
            {
                currentPassengerName = arr[0];
                currentPassengerEmail = arr[1];
                currentPassengerPhone = arr[2];
                currentPassengerAge = arr[4];
                currentPassengerPassword = arr[5];

                found = true;
                break;
            }
        }
                br.close();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error reading passengers.txt");
            }
            if(found) {
                JOptionPane.showMessageDialog(frame, "Login Successful!");
                passengerPanel();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid Email or Password!");
            }
        });

        frame.revalidate();
    }

    // ==========================
    // ADMIN PANEL
    // ==========================

    static void adminPanel()
    {
        clear();

        JLabel title = new JLabel("ADMIN PANEL", SwingConstants.CENTER);
        title.setBounds(0, 25, 780, 35);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        frame.add(title);

        // centered: 2 cols x 190 wide, gap 20, total 400, margin = (780-400)/2 = 190
       // NAYI lines (ye lagao):
// NAYI lines (ye lagao):
JButton addFlight    = makeBtn("Add Flight",    new Color(30,90,200), 190,  90, 190, 45);
JButton viewFlights  = makeBtn("View Flights",  new Color(30,90,200), 400,  90, 190, 45);

JButton deleteFlight = makeBtn("Delete Flight", RED,                  190, 155, 190, 45);
JButton bookings     = makeBtn("View Bookings", new Color(30,90,200), 400, 155, 190, 45);

JButton addStaff     = makeBtn("Add Staff",     new Color(23,138,80), 190, 220, 190, 45);
JButton viewStaff    = makeBtn("View Staff",    new Color(23,138,80), 400, 220, 190, 45);

JButton updateStaff  = makeBtn("Update Staff",  new Color(23,138,80), 190, 285, 190, 45);
JButton deleteStaff  = makeBtn("Delete Staff",  RED,                  400, 285, 190, 45);

JButton back         = makeBtn("Logout",        GREY,                 190, 355, 400, 45);
        frame.add(addFlight); frame.add(viewFlights);
        frame.add(addStaff);  frame.add(viewStaff);
        frame.add(bookings);  frame.add(back); frame.add(updateStaff); frame.add(deleteStaff); frame.add(deleteFlight);

        addFlight.addActionListener(e -> showAddFlightDialog());

        viewFlights.addActionListener(e -> {
            send("6");
            try { Thread.sleep(500); } catch(Exception ex) {}
            showFile("flights.txt", "Flights");
        });

       addStaff.addActionListener(e -> showAddStaffDialog());

        viewStaff.addActionListener(e -> {
           sendAll(new String[]{"4","1"});
        try { Thread.sleep(500); } catch(Exception ex) {}

        try {
        BufferedReader br = new BufferedReader(
            new FileReader(PROJECT_FOLDER + "\\staff.txt"));

        StringBuilder sb = new StringBuilder();

        // Header
        sb.append(String.format("%-20s %-8s %-5s %-20s %-10s\n",
                "Name", "ID", "Age", "Designation", "Salary"));
        sb.append("--------------------------------------------------------------\n");

        String line;
        while((line = br.readLine()) != null) {
            String[] arr = line.split("\\|");

            if(arr.length >= 5) {
                sb.append(String.format(
                    "%-20s %-8s %-5s %-20s %-10s\n",
                    arr[0], arr[1], arr[2], arr[3], arr[4]
                ));
            }
        }
        br.close();

        JTextArea area = new JTextArea(sb.toString());
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JOptionPane.showMessageDialog(frame,
                new JScrollPane(area),
                "Staff Records",
                JOptionPane.INFORMATION_MESSAGE);

        } catch(Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error reading staff file!");
    }
        });

        bookings.addActionListener(e -> showFile("Bookings.txt", "Bookings"));
        updateStaff.addActionListener(e -> showUpdateStaffDialog());

        deleteStaff.addActionListener(e -> showDeleteStaffDialog());

        deleteFlight.addActionListener(e -> showDeleteFlightDialog());
        back.addActionListener(e -> homeScreen());

        frame.revalidate();
    }

    // ==========================
    // PASSENGER PANEL
    // ==========================

    // ==========================
// PASSENGER PANEL
// ==========================

static void passengerPanel()
{
    clear();

    JLabel title = new JLabel("PASSENGER PANEL", SwingConstants.CENTER);
    title.setBounds(0, 25, 780, 35);
    title.setForeground(Color.WHITE);
    title.setFont(new Font("Segoe UI", Font.BOLD, 20));
    frame.add(title);

    JButton bookFlight = makeBtn("Book Flight",        new Color(30,90,200), 190,  90, 190, 45);
JButton cancel     = makeBtn("Cancel Booking",     RED,                  400,  90, 190, 45);
JButton tickets    = makeBtn("Generate Ticket",    new Color(23,138,80), 190, 155, 190, 45);
JButton flights    = makeBtn("View Flights",       new Color(30,90,200), 400, 155, 190, 45);
JButton profile    = makeBtn("Update Profile",     new Color(23,138,80), 190, 220, 190, 45);
JButton aiRecommend      = makeBtn("AI Recommend",       new Color(100,40,180),400, 220, 190, 45);
JButton back       = makeBtn("Logout",             GREY,                 190, 285, 400, 45);

frame.add(bookFlight); frame.add(cancel);
frame.add(tickets);    frame.add(flights);
frame.add(profile);    frame.add(aiRecommend);
frame.add(back);

bookFlight.addActionListener(e -> showBookFlightDialog());
cancel.addActionListener(e -> showCancelBookingDialog());
tickets.addActionListener(e -> showFile("tickets.txt", "Tickets"));
flights.addActionListener(e -> showFile("flights.txt", "Flights"));
profile.addActionListener(e -> showUpdateProfileDialog());
back.addActionListener(e -> homeScreen());

    bookFlight.addActionListener(e -> showBookFlightDialog());
    cancel.addActionListener(e -> showCancelBookingDialog());
    tickets.addActionListener(e -> showFile("tickets.txt", "Tickets"));
    flights.addActionListener(e -> showFile("flights.txt", "Flights"));
    profile.addActionListener(e -> showUpdateProfileDialog());
    back.addActionListener(e -> homeScreen());

    aiRecommend.addActionListener(e -> {

    String userQuery = JOptionPane.showInputDialog(
            frame,
            "Enter route or preference (e.g. ISL-KHI cheapest)"
    );

    if(userQuery == null || userQuery.trim().isEmpty())
        return;

    try
    {
        // 1. READ flights.txt
        StringBuilder flightData = new StringBuilder();

        BufferedReader br = new BufferedReader(
                new FileReader(PROJECT_FOLDER + "\\flights.txt")
        );

        String line;
        while((line = br.readLine()) != null)
        {
            flightData.append(line).append("\n");
        }
        br.close();

        // 2. CALL AI
       String result = AIRecommender.getRecommendation(
        flightData.toString(),
        userQuery
);

// extract clean text if JSON comes
String cleanResult = result;

JTextArea area = new JTextArea(cleanResult);
area.setEditable(false);
area.setLineWrap(true);
area.setWrapStyleWord(true);
area.setFont(new Font("Segoe UI", Font.PLAIN, 13));

JScrollPane scroll = new JScrollPane(area);
scroll.setPreferredSize(new Dimension(520, 320));

JOptionPane.showMessageDialog(frame, scroll, "AI Recommendation", JOptionPane.INFORMATION_MESSAGE);

    }
    catch(Exception ex)
    {
        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
    }
});

    frame.revalidate();
}

// ==========================
// BOOK FLIGHT DIALOG
// ==========================

static void showBookFlightDialog()
{
    JDialog d = new JDialog(frame, "Book Flight", true);
    d.setSize(600, 550);
    d.setLayout(null);
    d.setLocationRelativeTo(frame);
    d.setResizable(false);
    d.getContentPane().setBackground(new Color(11, 15, 30));

    // Title
    JLabel title = new JLabel("BOOK FLIGHT", SwingConstants.CENTER);
    title.setBounds(0, 15, 600, 30);
    title.setForeground(new Color(218, 168, 50));
    title.setFont(new Font("Segoe UI", Font.BOLD, 18));
    d.add(title);

    // Tour Type
    JLabel typeLabel = new JLabel("Select Tour Type:");
    typeLabel.setBounds(30, 60, 150, 20);
    typeLabel.setForeground(new Color(180, 180, 200));
    d.add(typeLabel);

    String[] tourTypes = {"Domestic", "International"};
    JComboBox<String> typeCB = new JComboBox<>(tourTypes);
    typeCB.setBounds(180, 58, 180, 25);
    typeCB.setBackground(new Color(30, 35, 55));
    typeCB.setForeground(Color.WHITE);
    d.add(typeCB);

    // Departure City
    JLabel depLabel = new JLabel("Departure City:");
    depLabel.setBounds(30, 100, 150, 20);
    depLabel.setForeground(new Color(180, 180, 200));
    d.add(depLabel);

    String[] domCities = {"[ISL] Islamabad", "[LHR] Lahore", "[KHI] Karachi", "[PWR] Peshawar"};
    String[] intlCities = {"[DUB] Dubai", "[IST] Istanbul", "[DOH] Doha", "[JED] Jeddah", "[TOK] Tokyo"};
    String[] pakCities = {"[ISL] Islamabad", "[LHR] Lahore", "[KHI] Karachi", "[PWR] Peshawar"};

    JComboBox<String> depCB = new JComboBox<>(pakCities);
    depCB.setBounds(180, 98, 180, 25);
    depCB.setBackground(new Color(30, 35, 55));
    depCB.setForeground(Color.WHITE);
    d.add(depCB);

    // Arrival City
    JLabel arrLabel = new JLabel("Arrival City:");
    arrLabel.setBounds(30, 140, 150, 20);
    arrLabel.setForeground(new Color(180, 180, 200));
    d.add(arrLabel);

    JComboBox<String> arrCB = new JComboBox<>(domCities);
    arrCB.setBounds(180, 138, 180, 25);
    arrCB.setBackground(new Color(30, 35, 55));
    arrCB.setForeground(Color.WHITE);
    d.add(arrCB);

    // Update arrival cities when type changes
    typeCB.addActionListener(ev -> {
        arrCB.removeAllItems();
        String[] cities = typeCB.getSelectedIndex() == 0 ? domCities : intlCities;
        for(String c : cities) arrCB.addItem(c);
    });

    // Search Button
    JButton searchBtn = makeBtn("Search Flights", BLUE, 180, 185, 180, 30);
    d.add(searchBtn);

    // Results Area
    JTextArea resultsArea = new JTextArea();
    resultsArea.setEditable(false);
    resultsArea.setFont(new Font("Consolas", Font.PLAIN, 12));
    resultsArea.setBackground(new Color(30, 35, 55));
    resultsArea.setForeground(Color.WHITE);
    JScrollPane scrollPane = new JScrollPane(resultsArea);
    scrollPane.setBounds(30, 225, 540, 150);
    d.add(scrollPane);

    // Flight Selection
    JLabel flightSelectLabel = new JLabel("Select Flight #:");
    flightSelectLabel.setBounds(30, 385, 120, 20);
    flightSelectLabel.setForeground(new Color(180, 180, 200));
    d.add(flightSelectLabel);

    JTextField flightNoTF = makeInput("e.g. PK102", 150, 383, 150);
    d.add(flightNoTF);

    // Seat Class
    JLabel seatLabel = new JLabel("Seat Class:");
    seatLabel.setBounds(320, 385, 100, 20);
    seatLabel.setForeground(new Color(180, 180, 200));
    d.add(seatLabel);

    String[] seatClasses = {"Economy", "Business", "First Class"};
    JComboBox<String> seatCB = new JComboBox<>(seatClasses);
    seatCB.setBounds(420, 383, 120, 25);
    seatCB.setBackground(new Color(30, 35, 55));
    seatCB.setForeground(Color.WHITE);
    d.add(seatCB);

    // Passenger Type
    JLabel passTypeLabel = new JLabel("Passenger Type:");
    passTypeLabel.setBounds(30, 425, 120, 20);
    passTypeLabel.setForeground(new Color(180, 180, 200));
    d.add(passTypeLabel);

    String[] passTypes = {"Adult", "Child", "Infant"};
    JComboBox<String> passTypeCB = new JComboBox<>(passTypes);
    passTypeCB.setBounds(150, 423, 120, 25);
    passTypeCB.setBackground(new Color(30, 35, 55));
    passTypeCB.setForeground(Color.WHITE);
    d.add(passTypeCB);

    // Baggage
    JLabel baggageLabel = new JLabel("Baggage:");
    baggageLabel.setBounds(290, 425, 80, 20);
    baggageLabel.setForeground(new Color(180, 180, 200));
    d.add(baggageLabel);

    String[] baggageTypes = {"Cabin (7kg) - Free", "Check-in (20kg) - 5000", "Check-in (30kg) - 8000"};
    JComboBox<String> baggageCB = new JComboBox<>(baggageTypes);
    baggageCB.setBounds(370, 423, 180, 25);
    baggageCB.setBackground(new Color(30, 35, 55));
    baggageCB.setForeground(Color.WHITE);
    d.add(baggageCB);

    // Price Label
    JLabel priceLabel = new JLabel("");
    priceLabel.setBounds(30, 460, 250, 20);
    priceLabel.setForeground(new Color(94, 207, 160));
    priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    d.add(priceLabel);

    // Book Button
    JButton bookBtn = makeBtn("Confirm Booking", GREEN, 380, 455, 170, 35);
    d.add(bookBtn);

    // Search Flights Action
    searchBtn.addActionListener(ev -> {
        String dep = (String) depCB.getSelectedItem();
        String arr = (String) arrCB.getSelectedItem();
        String type = (String) typeCB.getSelectedItem();

        if(dep.equals(arr)) {
            JOptionPane.showMessageDialog(d, "Departure and Arrival cannot be same!");
            return;
        }

        String results = "";
        try {
            BufferedReader br = new BufferedReader(new FileReader(PROJECT_FOLDER + "\\flights.txt"));
            String line;
            while((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if(parts.length >= 12) {
                    String fileType = parts[1].trim();
                    String fileDep = parts[2].trim();
                    String fileArr = parts[3].trim();
                    
                    if(fileType.equals(type) && fileDep.equals(dep) && fileArr.equals(arr)) {
                        String flightNo = parts[0].trim();
                        String date = parts[4].trim();
                        String depTime = parts[5].trim();
                        String arrTime = parts[6].trim();
                        String seats = parts[7].trim();
                        String eco = parts[10].trim();
                        String price = parts[11].trim();
                        
                        results += "Flight: " + flightNo + " | " + date + " | " + depTime + "-" + arrTime + "\n";
                        results += "Seats: " + seats + " (Economy: " + eco + ") | Price: PKR " + price + "\n\n";
                    }
                }
            }
            br.close();
        } catch(Exception ex) {
            results = "Error reading flights!";
        }

        if(results.isEmpty()) {
            results = "No flights found for this route!";
        }
        
        resultsArea.setText(results);
    });

    // Book Button Action - WITH PROPER TICKET FORMAT
    bookBtn.addActionListener(ev -> {
        String flightNo = flightNoTF.getText().trim();
        if(flightNo.isEmpty()) {
            JOptionPane.showMessageDialog(d, "Please enter flight number!");
            return;
        }

        String seatClass = (String) seatCB.getSelectedItem();
        String passType = (String) passTypeCB.getSelectedItem();
        String baggage = (String) baggageCB.getSelectedItem();

        // Get all flight details
        String flightDetails = "";
        String depCity = "", arrCity = "", depDate = "", depTime = "", arrTime = "";
        double basePrice = 0;
        
        try {
            BufferedReader br = new BufferedReader(new FileReader(PROJECT_FOLDER + "\\flights.txt"));
            String line;
            while((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if(parts[0].trim().equals(flightNo)) {
                    depCity = parts[2].trim();
                    arrCity = parts[3].trim();
                    depDate = parts[4].trim();
                    depTime = parts[5].trim();
                    arrTime = parts[6].trim();
                    basePrice = Double.parseDouble(parts[11].trim());
                    break;
                }
            }
            br.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(d, "Flight not found!");
            return;
        }

        if(basePrice == 0) {
            JOptionPane.showMessageDialog(d, "Flight not found!");
            return;
        }

        double multiplier = 1.0;
        if(seatClass.equals("Business")) multiplier = 1.8;
        else if(seatClass.equals("First Class")) multiplier = 2.5;

        double passMultiplier = 1.0;
        if(passType.equals("Child")) passMultiplier = 0.75;
        else if(passType.equals("Infant")) passMultiplier = 0.10;

        double baggageCost = 0;
        String baggageWeight = "7 KG";
        if(baggage.contains("20kg")) { baggageCost = 5000; baggageWeight = "20 KG"; }
        else if(baggage.contains("30kg")) { baggageCost = 8000; baggageWeight = "30 KG"; }

        double totalPrice = basePrice * multiplier * passMultiplier + baggageCost;

        int confirm = JOptionPane.showConfirmDialog(d,
            "Confirm Booking?\n\nFlight: " + flightNo + "\nSeat: " + seatClass + "\nPassenger: " + passType + "\nBaggage: " + baggage + "\n\nTotal Price: PKR " + String.format("%.2f", totalPrice),
            "Confirm", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {
            try {
                // Update flight seats
                updateFlightSeats(flightNo, seatClass);
                
                // ===== GENERATE TICKET IN PROPER FORMAT =====
                String passengerName = currentPassengerName;
                String passengerEmail = currentPassengerEmail;  
                
                String ticketFormat = 
                    "=====================================\n" +
                    "             HAM AIRLINES            \n" +
                    "=====================================\n" +
                    "Passenger Name : " + passengerName + "\n" +
                    "Passenger Email: " + passengerEmail + "\n" +
                    "Flight No      : " + flightNo + "\n" +
                    "Departure      : " + depCity + "\n" +
                    "Arrival        : " + arrCity + "\n" +
                    "Departure Date : " + depDate + "\n" +
                    "Departure Time : " + depTime + "\n" +
                    "Arrival Time   : " + arrTime + "\n" +
                    "Seat Class     : " + seatClass + "\n" +
                    "Passenger Type : " + passType + "\n" +
                    "Baggage Weight : " + baggageWeight + "\n" +
                    "Final Price    : PKR" + String.format("%.2f", totalPrice) + "\n" +
                    "=====================================\n\n" +
                    "         FLY SAFE, FLY BETTER\n" +
                    "=====================================\n";
                
                // Save ticket
                FileWriter tw = new FileWriter(PROJECT_FOLDER + "\\tickets.txt", true);
                tw.write(ticketFormat);
                tw.close();
                
                // Save booking
                FileWriter fw = new FileWriter(PROJECT_FOLDER + "\\bookings.txt", true);
                fw.write(passengerName + "|" + passengerEmail + "|" + flightNo + "|" + depCity + "|" + arrCity + "|" + depDate + "|" + seatClass + "|" + passType + "|" + baggageWeight + "|" + totalPrice + "\n");
                fw.close();
                
                JOptionPane.showMessageDialog(d, "Flight Booked Successfully!\nCheck tickets.txt for your ticket.");
                d.dispose();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(d, "Error booking flight: " + ex.getMessage());
            }
        }
    });

    d.setVisible(true);
}

// ==========================
// UPDATE FLIGHT SEATS
// ==========================

static void updateFlightSeats(String flightNo, String seatClass) {
    try {
        File inputFile = new File(PROJECT_FOLDER + "\\flights.txt");
        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        String line;
        String newFileContent = "";
        
        while((line = br.readLine()) != null) {
            String[] parts = line.split("\\|");
            if(parts[0].trim().equals(flightNo)) {
                int totalSeats = Integer.parseInt(parts[7].trim());
                int fc = Integer.parseInt(parts[8].trim());
                int biz = Integer.parseInt(parts[9].trim());
                int eco = Integer.parseInt(parts[10].trim());
                
                if(seatClass.equals("Economy") && eco > 0) {
                    parts[10] = String.valueOf(eco - 1);
                    totalSeats--;
                } else if(seatClass.equals("Business") && biz > 0) {
                    parts[9] = String.valueOf(biz - 1);
                    totalSeats--;
                } else if(seatClass.equals("First Class") && fc > 0) {
                    parts[8] = String.valueOf(fc - 1);
                    totalSeats--;
                }
                parts[7] = String.valueOf(totalSeats);
                line = String.join("|", parts);
            }
            newFileContent += line + "\n";
        }
        br.close();
        
        FileWriter fw = new FileWriter(inputFile);
        fw.write(newFileContent);
        fw.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
}

// ==========================
// CANCEL BOOKING DIALOG
// ==========================

static void showCancelBookingDialog()
{
    JDialog d = new JDialog(frame, "Cancel Booking", true);
    d.setSize(400, 280);
    d.setLayout(null);
    d.setLocationRelativeTo(frame);
    d.getContentPane().setBackground(new Color(11, 15, 30));

    JLabel title = new JLabel("CANCEL BOOKING", SwingConstants.CENTER);
    title.setBounds(0, 15, 400, 30);
    title.setForeground(RED);
    title.setFont(new Font("Segoe UI", Font.BOLD, 18));
    d.add(title);

    JLabel flightLabel = new JLabel("Flight Number:");
    flightLabel.setBounds(30, 70, 100, 20);
    flightLabel.setForeground(new Color(180, 180, 200));
    d.add(flightLabel);

    JTextField flightTF = makeInput("e.g. PK102", 130, 68, 230);
    d.add(flightTF);

    JButton cancelBtn = makeBtn("Cancel Booking", RED, 30, 150, 340, 35);
    d.add(cancelBtn);

    cancelBtn.addActionListener(ev -> {
        String flightNo = flightTF.getText().trim();
        if(flightNo.isEmpty()) {
            JOptionPane.showMessageDialog(d, "Please Enter Flight Number!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(d,
            "Are you sure you want to cancel this booking?",
            "Confirm Cancel", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {
            try {
                File file = new File(PROJECT_FOLDER + "\\bookings.txt");
                BufferedReader br = new BufferedReader(new FileReader(file));
                StringBuilder data = new StringBuilder();
                String line;
                boolean found = false;

                while((line = br.readLine()) != null) {
                    String[] p = line.split("\\|");
                    // match by passenger email AND flight number
                    if(p.length >= 3 &&
                       p[1].trim().equals(currentPassengerEmail) &&
                       p[2].trim().equals(flightNo)) {
                        found = true;
                        continue; // skip this line = delete it
                    }
                    data.append(line).append("\n");
                }
                br.close();

                FileWriter fw = new FileWriter(file, false);
                fw.write(data.toString());
                fw.close();

                if(found)
                    JOptionPane.showMessageDialog(d, "Booking Cancelled Successfully!");
                else
                    JOptionPane.showMessageDialog(d, "No booking found for this flight!");

                d.dispose();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(d, "Error cancelling booking: " + ex.getMessage());
            }
        }
    });

    d.setVisible(true);
}


// ==========================
// UPDATE PROFILE DIALOG
// ==========================


static void showUpdateProfileDialog()
{
    JDialog d = new JDialog(frame, "Update Profile", true);
    d.setSize(450, 420);
    d.setLayout(null);
    d.setLocationRelativeTo(frame);
    d.getContentPane().setBackground(new Color(11,15,30));

    JLabel title = new JLabel("UPDATE PROFILE", SwingConstants.CENTER);
    title.setBounds(0,15,450,30);
    title.setForeground(new Color(218,168,50));
    title.setFont(new Font("Segoe UI", Font.BOLD, 18));
    d.add(title);

    JLabel nameLabel = new JLabel("Name");
    nameLabel.setBounds(30,70,120,20);
    nameLabel.setForeground(Color.WHITE);
    d.add(nameLabel);

    JTextField nameTF =
        makeInput(currentPassengerName,30,90,370);
    nameTF.setText(currentPassengerName);
    nameTF.setForeground(Color.WHITE);
    d.add(nameTF);

    JLabel phoneLabel = new JLabel("Phone");
    phoneLabel.setBounds(30,130,120,20);
    phoneLabel.setForeground(Color.WHITE);
    d.add(phoneLabel);

    JTextField phoneTF =
        makeInput(currentPassengerPhone,30,150,370);
    phoneTF.setText(currentPassengerPhone);
    phoneTF.setForeground(Color.WHITE);
    d.add(phoneTF);

    JLabel emailLabel = new JLabel("Email");
    emailLabel.setBounds(30,190,120,20);
    emailLabel.setForeground(Color.WHITE);
    d.add(emailLabel);

    JTextField emailTF =
        makeInput(currentPassengerEmail,30,210,370);
    emailTF.setText(currentPassengerEmail);
    emailTF.setForeground(Color.WHITE);
    d.add(emailTF);

    JLabel passLabel = new JLabel("New Password");
    passLabel.setBounds(30,250,150,20);
    passLabel.setForeground(Color.WHITE);
    d.add(passLabel);

    JTextField passTF =
        makeInput(currentPassengerPassword,30,270,370);
    passTF.setText(currentPassengerPassword);
    passTF.setForeground(Color.WHITE);
    d.add(passTF);

    JButton updateBtn =
        makeBtn("Update Profile", GREEN,30,315,370,35);

    d.add(updateBtn);

    updateBtn.addActionListener(ev ->
    {
        String newName  = nameTF.getText().trim();
        String newPhone = phoneTF.getText().trim();
        String newEmail = emailTF.getText().trim();
        String newPass  = passTF.getText().trim();

        try
        {
            File file =
                new File(PROJECT_FOLDER + "\\passengers.txt");

            BufferedReader br =
                new BufferedReader(new FileReader(file));

            String line;
            StringBuilder data = new StringBuilder();

            while((line = br.readLine()) != null)
            {
                String[] arr = line.split(" ");

                if(arr.length >= 6 &&
                   arr[1].equals(currentPassengerEmail))
                {
                    line =
                        newName + " " +
                        newEmail + " " +
                        newPhone + " " +
                        "0" + " " +
                        currentPassengerAge + " " +
                        newPass;
                }

                data.append(line).append("\n");
            }

            br.close();

            FileWriter fw =
                new FileWriter(file,false);

            fw.write(data.toString());
            fw.close();

            currentPassengerName = newName;
            currentPassengerEmail = newEmail;
            currentPassengerPhone = newPhone;
            currentPassengerPassword = newPass;

            JOptionPane.showMessageDialog(
                d,
                "Profile Updated Successfully!"
            );

            d.dispose();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(
                d,
                "Error Updating Profile!\n" + ex.getMessage()
            );
        }
    });

    d.setVisible(true);
}

    // ==========================
    // ADD FLIGHT DIALOG
    // ==========================

  static void showAddFlightDialog()
{
    JDialog d = new JDialog(frame, "Add Flight", true);
    d.setSize(420, 540);
    d.setLayout(null);
    d.setLocationRelativeTo(frame);
    d.setResizable(false);
    d.getContentPane().setBackground(new Color(11, 15, 30));

    // ---- Title ----
    JLabel title = new JLabel("ADD FLIGHT", SwingConstants.CENTER);
    title.setBounds(0, 15, 420, 28);
    title.setForeground(new Color(218, 168, 50));
    title.setFont(new Font("Segoe UI", Font.BOLD, 18));
    d.add(title);

    // ---- Flight Type ----
    JLabel typeLabel = new JLabel("Flight Type:");
    typeLabel.setBounds(30, 55, 150, 20);
    typeLabel.setForeground(new Color(180, 180, 200));
    typeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(typeLabel);

    String[] types = {"Domestic", "International"};
    JComboBox<String> typeCB = new JComboBox<>(types);
    typeCB.setBounds(30, 75, 360, 28);
    typeCB.setBackground(new Color(30, 35, 55));
    typeCB.setForeground(Color.WHITE);
    typeCB.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(typeCB);

    // ---- Flight Number ----
    JLabel fnoLabel = new JLabel("Flight Number:");
    fnoLabel.setBounds(30, 113, 150, 20);
    fnoLabel.setForeground(new Color(180, 180, 200));
    fnoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(fnoLabel);

    JTextField fnoTF = makeInput("e.g. PK592", 30, 133, 360);
    d.add(fnoTF);

    // ---- Departure ----
    JLabel depLabel = new JLabel("Departure City (Pakistan):");
    depLabel.setBounds(30, 171, 200, 20);
    depLabel.setForeground(new Color(180, 180, 200));
    depLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(depLabel);

    String[] pakCities = {"[ISL] Islamabad", "[LHR] Lahore", "[KHI] Karachi", "[PWR] Peshawar"};
    JComboBox<String> depCB = new JComboBox<>(pakCities);
    depCB.setBounds(30, 191, 360, 28);
    depCB.setBackground(new Color(30, 35, 55));
    depCB.setForeground(Color.WHITE);
    depCB.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(depCB);

    // ---- Destination ----
    JLabel arrLabel = new JLabel("Destination City:");
    arrLabel.setBounds(30, 229, 200, 20);
    arrLabel.setForeground(new Color(180, 180, 200));
    arrLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(arrLabel);

    // domestic cities
    String[] domCities  = {"[LHR] Lahore", "[KHI] Karachi", "[ISL] Islamabad", "[PWR] Peshawar"};
    // international cities
    String[] intlCities = {"[DUB] Dubai", "[IST] Istanbul", "[DOH] Doha", "[JED] Jeddah", "[TOK] Tokyo"};

    JComboBox<String> arrCB = new JComboBox<>(intlCities);
    arrCB.setBounds(30, 249, 360, 28);
    arrCB.setBackground(new Color(30, 35, 55));
    arrCB.setForeground(Color.WHITE);
    arrCB.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(arrCB);

    // update destination list when type changes
    typeCB.addActionListener(ev -> {
        arrCB.removeAllItems();
        String[] cities = typeCB.getSelectedIndex() == 0 ? domCities : intlCities;
        for(String c : cities) arrCB.addItem(c);
    });

    // ---- Date ----
    JLabel dateLabel = new JLabel("Departure Date (DD-MM-YYYY):");
    dateLabel.setBounds(30, 287, 250, 20);
    dateLabel.setForeground(new Color(180, 180, 200));
    dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(dateLabel);

    JTextField dateTF = makeInput("e.g. 30-06-2026", 30, 307, 360);
    d.add(dateTF);

    // ---- Times ----
    JLabel depTimeLabel = new JLabel("Departure Time:");
    depTimeLabel.setBounds(30, 343, 150, 20);
    depTimeLabel.setForeground(new Color(180, 180, 200));
    depTimeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(depTimeLabel);

    JTextField depTimeTF = makeInput("e.g. 03:00", 30, 363, 165);
    d.add(depTimeTF);

    JLabel arrTimeLabel = new JLabel("Arrival Time:");
    arrTimeLabel.setBounds(225, 343, 150, 20);
    arrTimeLabel.setForeground(new Color(180, 180, 200));
    arrTimeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(arrTimeLabel);

    JTextField arrTimeTF = makeInput("e.g. 09:30", 225, 363, 165);
    d.add(arrTimeTF);

    // ---- Seats ----
    JLabel seatsLabel = new JLabel("Total Seats:");
    seatsLabel.setBounds(30, 400, 95, 20);
    seatsLabel.setForeground(new Color(180, 180, 200));
    seatsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(seatsLabel);

    JTextField seatsTF = makeInput("e.g. 100", 30, 420, 95);
    d.add(seatsTF);

    JLabel fcLabel = new JLabel("First Class:");
    fcLabel.setBounds(140, 400, 60, 20);
    fcLabel.setForeground(new Color(180, 180, 200));
    fcLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(fcLabel);

    JTextField fcTF = makeInput("e.g. 15", 140, 420, 60);
    d.add(fcTF);

    JLabel bizLabel = new JLabel("Business:");
    bizLabel.setBounds(220, 400, 60, 20);
    bizLabel.setForeground(new Color(180, 180, 200));
    bizLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(bizLabel);

    JTextField bizTF = makeInput("e.g. 15", 220, 420, 60);
    d.add(bizTF);

    // ---- Base Price ----
    JLabel priceLabel = new JLabel("Base Price:");
    priceLabel.setBounds(295, 400, 95, 20);
    priceLabel.setForeground(new Color(180, 180, 200));
    priceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
    d.add(priceLabel);

    JTextField priceTF = makeInput("e.g. 40000", 295, 420, 95);
    d.add(priceTF);

    // ---- Add Button ----
    JButton addBtn = makeBtn("Add Flight", new Color(30, 90, 200), 30, 458, 360, 32);
    d.add(addBtn);

   // Update addBtn action listener in showAddFlightDialog:

addBtn.addActionListener(ev -> {
    String fNo      = fnoTF.getText().trim();
    String dep      = (String) depCB.getSelectedItem();  // "[ISL] Islamabad" etc
    String arr      = (String) arrCB.getSelectedItem();  // "[DUB] Dubai" etc
    String date     = dateTF.getText().trim();
    String depTime  = depTimeTF.getText().trim();
    String arrTime  = arrTimeTF.getText().trim();
    String seats    = seatsTF.getText().trim();
    String fc       = fcTF.getText().trim();
    String biz      = bizTF.getText().trim();
    String price    = priceTF.getText().trim();
    String tourType = (String) typeCB.getSelectedItem(); // "Domestic" or "International"

    // Calculate economy seats
    int economy = 0;
    try {
        int totalSeats = Integer.parseInt(seats);
        int firstClassSeats = Integer.parseInt(fc);
        int businessSeats = Integer.parseInt(biz);
        economy = totalSeats - firstClassSeats - businessSeats;
        if (economy < 0) {
            economy = 0;
        }
    } catch(Exception ex) {
        JOptionPane.showMessageDialog(d, "Invalid seat numbers!");
        return;
    }

    if(fNo.isEmpty() || date.isEmpty() || depTime.isEmpty() || arrTime.isEmpty()
       || seats.isEmpty() || fc.isEmpty() || biz.isEmpty() || price.isEmpty()) {
        JOptionPane.showMessageDialog(d, "Please fill all fields!");
        return;
    }

    try
    {
       FileWriter fw = new FileWriter(PROJECT_FOLDER + "\\flights.txt", true);

        // Format: flightNum|type|depCity|arrCity|depDate|depTime|arrTime|seats|firstClass|business|economy|price
        fw.write(fNo + "|" + tourType + "|" + dep + "|" + arr + "|" + date + "|" 
               + depTime + "|" + arrTime + "|" + seats + "|" + fc + "|" + biz + "|" 
               + economy + "|" + price + "\n");
        fw.close();
        
        JOptionPane.showMessageDialog(d, "Flight Added Successfully!");
        d.dispose();
    }
    catch(Exception ex)
    {
        JOptionPane.showMessageDialog(d, "Error saving flight data!");
    }
});

    d.setVisible(true);
}

    static void showFile(String fileName, String title)
{
    JFrame f = new JFrame(title);
    f.setSize(650, 450);
    f.setLayout(null);
    f.setLocationRelativeTo(null);
    f.setResizable(true);
    f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    
    JTextArea area = new JTextArea();
    area.setEditable(false);
    area.setFont(new Font("Consolas", Font.PLAIN, 14));
    area.setBackground(new Color(30, 35, 55));
    area.setForeground(Color.WHITE);
    area.setBounds(0, 0, 650, 450);
    
    String content = "";
    try {
       File file = new File(PROJECT_FOLDER + "\\" + fileName);  
        if(!file.exists()) {
            content = "FILE NOT FOUND!\n\n" + fileName + "\n\nThis file has not been created yet.";
        } else {
            BufferedReader br = new BufferedReader(new FileReader(PROJECT_FOLDER + "\\" + fileName));
            String line;
            if(fileName.equalsIgnoreCase("flights.txt"))
{
    content += String.format(
        "%-8s %-15s %-20s %-20s %-12s %-8s %-8s %-6s %-6s %-6s %-6s %-8s%n",
        "Flight",
        "Type",
        "Departure",
        "Arrival",
        "Date",
        "Dep",
        "Arr",
        "Seats",
        "FC",
        "Biz",
        "Eco",
        "Price"
    );

    content += "-----------------------------------------------------------------------------------------------------------------------------\n";
}
 else if(fileName.equalsIgnoreCase("Bookings.txt")) {
                content += String.format(
                    "%-15s %-25s %-8s %-20s %-20s %-12s %-12s %-10s %-10s %-10s%n",
                    "Name","Email","Flight","Departure","Arrival",
                    "Date","Seat","Type","Baggage","Price"
                );
                content += "-----------------------------------------------------------------------------------------------------------------------------------------------------------\n";
            }

           while((line = br.readLine()) != null) {
                String[] p = line.split("\\|");

                if(fileName.equalsIgnoreCase("flights.txt") && p.length >= 12) {
                    content += String.format(
                        "%-8s %-15s %-20s %-20s %-12s %-8s %-8s %-6s %-6s %-6s %-6s %-8s%n",
            p[0],  // Flight No
            p[1],  // Type
            p[2],  // Departure
            p[3],  // Arrival
            p[4],  // Date
            p[5],  // Dep Time
            p[6],  // Arr Time
            p[7],  // Seats
            p[8],  // FC
            p[9],  // Business
            p[10], // Economy
            p[11]  // Price

                    );
                }
                else if(fileName.equalsIgnoreCase("Bookings.txt") && p.length >= 9) {
                    String bName, bEmail, bFlight, bDep, bArr, bDate, bSeat, bType, bBaggage, bPrice;

                    bName    = p[0];
                    bEmail   = p[1];
                    bFlight  = p[2];
                    bDep     = p[3];
                    bArr     = p[4];

                    // old booking: no date field (p[5] is seat class like "Economy")
                    if(!p[5].contains("-")) {
                        bDate    = "N/A";
                        bSeat    = p[5];
                        bType    = p.length > 6 ? p[6] : "N/A";
                        bBaggage = p.length > 7 ? p[7] : "N/A";
                        bPrice   = p.length > 8 ? p[8] : "N/A";
                    } else {
                        // new booking: has date field
                        bDate    = p[5];
                        bSeat    = p.length > 6 ? p[6] : "N/A";
                        bType    = p.length > 7 ? p[7] : "N/A";
                        bBaggage = p.length > 8 ? p[8] : "N/A";
                        bPrice   = p.length > 9 ? p[9] : "N/A";
                    }

                    content += String.format(
                        "%-15s %-25s %-8s %-20s %-20s %-12s %-12s %-10s %-10s %-10s%n",
                        bName, bEmail, bFlight, bDep, bArr,
                        bDate, bSeat, bType, bBaggage, bPrice
                    );
                }
                else {
                    content += line + "\n";
                }
            }

            br.close();

            if(content.isEmpty()) {
                content = "No data found in " + fileName;
            }
        }
    } catch(Exception e) {
        content = "ERROR reading " + fileName + "!\n\n" + e.getMessage();
    }

    area.setText(content);

    JScrollPane sp = new JScrollPane(area);
    sp.setBounds(0, 0, 650, 450);
    f.add(sp);

    f.setVisible(true);
}
    static void showAddStaffDialog()
{
    JDialog d = new JDialog(frame, "Add Staff", true);
    d.setSize(420, 420);
    d.setLayout(null);
    d.setLocationRelativeTo(frame);
    d.setResizable(false);
    d.getContentPane().setBackground(new Color(11,15,30));

    JLabel title = new JLabel("ADD STAFF", SwingConstants.CENTER);
    title.setBounds(0, 15, 420, 30);
    title.setForeground(new Color(218,168,50));
    title.setFont(new Font("Segoe UI", Font.BOLD, 18));
    d.add(title);

    JLabel nLabel = new JLabel("Staff Name");
    nLabel.setBounds(30,60,150,20);
    nLabel.setForeground(new Color(180,180,200));
    d.add(nLabel);

    JTextField nameTF = makeInput("Enter Staff Name",30,80,360);
    d.add(nameTF);

    JLabel idLabel = new JLabel("Staff ID");
    idLabel.setBounds(30,120,150,20);
    idLabel.setForeground(new Color(180,180,200));
    d.add(idLabel);

    JTextField idTF = makeInput("Enter Staff ID",30,140,360);
    d.add(idTF);

    JLabel ageLabel = new JLabel("Age");
    ageLabel.setBounds(30,180,150,20);
    ageLabel.setForeground(new Color(180,180,200));
    d.add(ageLabel);

    JTextField ageTF = makeInput("Enter Age",30,200,360);
    d.add(ageTF);

    JLabel posLabel = new JLabel("Position");
    posLabel.setBounds(30,240,150,20);
    posLabel.setForeground(new Color(180,180,200));
    d.add(posLabel);

    String positions[] =
    {
        "Pilot",
        "Air Hostess",
        "Flight Engineer",
        "First Officer"
    };

    JComboBox<String> posCB = new JComboBox<>(positions);
    posCB.setBounds(30,260,360,30);
    posCB.setBackground(new Color(30,35,55));
    posCB.setForeground(Color.WHITE);
    d.add(posCB);
    
    // Salary label (dynamic)
    JLabel salaryLabel = new JLabel("Salary: 200000 (Auto)");
    salaryLabel.setBounds(30,305,360,20);
    salaryLabel.setForeground(new Color(94,207,160));
    d.add(salaryLabel);

    // Update salary when position changes
    posCB.addActionListener(ev -> {
        String salaryStr;
        switch(posCB.getSelectedIndex())
        {
            case 0: salaryStr = "200000"; break;  // Pilot
            case 1: salaryStr = "80000"; break;   // Air Hostess
            case 2: salaryStr = "150000"; break;  // Flight Engineer
            case 3: salaryStr = "180000"; break;   // First Officer
            default: salaryStr = "0";
        }
        salaryLabel.setText("Salary: " + salaryStr + " (Auto)");
    });

    JButton addBtn = makeBtn(
        "Add Staff",
        new Color(23,138,80),
        30,
        340,
        360,
        35
    );

    d.add(addBtn);

    addBtn.addActionListener(ev ->
    {
        String name = nameTF.getText().trim();
        String id   = idTF.getText().trim();
        String age  = ageTF.getText().trim();
        String position = positions[posCB.getSelectedIndex()];
        
        String salary;
        switch(posCB.getSelectedIndex())
        {
            case 0: salary = "200000"; break;
            case 1: salary = "80000"; break;
            case 2: salary = "150000"; break;
            case 3: salary = "180000"; break;
            default: salary = "0";
        }

        if(name.isEmpty() || id.isEmpty() || age.isEmpty())
        {
            JOptionPane.showMessageDialog(
                d,
                "Please fill all fields!"
            );
            return;
        }

        try
        {
            FileWriter fw = new FileWriter(PROJECT_FOLDER + "\\staff.txt", true);
            fw.write(name + "|" + id + "|" + age + "|" + position + "|" + salary + "\n");
            fw.close();
            
            JOptionPane.showMessageDialog(
                d,
                "Staff Added Successfully!"
            );
            
            d.dispose();
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(
                d,
                "Error saving staff data!"
            );
        }
    });

    d.setVisible(true);
}

static void showDeleteFlightDialog()
{
    String flightNo = JOptionPane.showInputDialog(
            frame,
            "Enter Flight Number:");

    if(flightNo == null || flightNo.trim().isEmpty())
        return;

    try
    {
        File file =
            new File(PROJECT_FOLDER + "\\flights.txt");

        BufferedReader br =
            new BufferedReader(new FileReader(file));

        StringBuilder data =
            new StringBuilder();

        String line;
        boolean found = false;

        while((line = br.readLine()) != null)
        {
            if(line.startsWith(flightNo + "|"))
            {
                found = true;
                continue;
            }

            data.append(line).append("\n");
        }

        br.close();

        FileWriter fw =
            new FileWriter(file,false);

        fw.write(data.toString());
        fw.close();

        if(found)
            JOptionPane.showMessageDialog(frame,
                    "Flight Deleted Successfully!");
        else
            JOptionPane.showMessageDialog(frame,
                    "Flight Not Found!");
    }
    catch(Exception ex)
    {
        JOptionPane.showMessageDialog(frame,
                ex.getMessage());
    }
}


static void showDeleteStaffDialog()
{
    String staffId =
        JOptionPane.showInputDialog(
                frame,
                "Enter Staff ID to Delete:");

    if(staffId == null || staffId.trim().isEmpty())
        return;

    try
    {
        File file =
            new File(PROJECT_FOLDER + "\\staff.txt");

        BufferedReader br =
            new BufferedReader(new FileReader(file));

        StringBuilder data =
            new StringBuilder();

        String line;
        boolean found = false;

        while((line = br.readLine()) != null)
        {
            String[] p = line.split("\\|");

            if(p.length >= 2 &&
               p[1].trim().equals(staffId.trim()))
            {
                found = true;
                continue; // skip this line (delete it)
            }

            data.append(line).append("\n");
        }

        br.close();

        FileWriter fw =
            new FileWriter(file, false);

        fw.write(data.toString());
        fw.close();

        if(found)
            JOptionPane.showMessageDialog(frame,
                    "Staff Deleted Successfully!");
        else
            JOptionPane.showMessageDialog(frame,
                    "Staff Not Found!");
    }
    catch(Exception ex)
    {
        JOptionPane.showMessageDialog(frame,
                ex.getMessage());
    }
}

static void showUpdateStaffDialog()
{
    String staffId =
        JOptionPane.showInputDialog(
                frame,
                "Enter Staff ID:");

    if(staffId == null || staffId.trim().isEmpty())
        return;

    String newName =
        JOptionPane.showInputDialog(
                frame,
                "New Name:");

    String newAge =
        JOptionPane.showInputDialog(
                frame,
                "New Age:");

    try
    {
        File file =
            new File(PROJECT_FOLDER + "\\staff.txt");

        BufferedReader br =
            new BufferedReader(
                    new FileReader(file));

        StringBuilder data =
            new StringBuilder();

        String line;
        boolean found = false;

        while((line = br.readLine()) != null)
        {
            String[] p = line.split("\\|");

            if(p.length >= 5 &&
               p[1].equals(staffId))
            {
                found = true;

                line =
                    newName + "|" +
                    p[1] + "|" +
                    newAge + "|" +
                    p[3] + "|" +
                    p[4];
            }

            data.append(line).append("\n");
        }

        br.close();

        FileWriter fw =
            new FileWriter(file,false);

        fw.write(data.toString());
        fw.close();

        if(found)
            JOptionPane.showMessageDialog(frame,
                    "Staff Updated Successfully!");
        else
            JOptionPane.showMessageDialog(frame,
                    "Staff Not Found!");
    }
    catch(Exception ex)
    {
        JOptionPane.showMessageDialog(frame,
                ex.getMessage());
    }
}

}