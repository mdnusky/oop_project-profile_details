import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

public class StudentDashboard extends JFrame {
    private JPanel card;
    private CardLayout cardLayout;
    private JButton profileBtn, timetableBtn, coursesBtn;

    public StudentDashboard() {
        setTitle("Student Dashboard");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        JPanel left = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE); g2d.fillOval(100, 25, 30, 30);
                Path2D.Double shoulders = new Path2D.Double();
                shoulders.moveTo(85, 75); shoulders.quadTo(115, 55, 145, 75); shoulders.closePath(); g2d.fill(shoulders);
                g2d.fillOval(90, 400, 50, 50); g2d.setColor(new Color(128, 64, 255));
                g2d.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2d.drawPolyline(new int[]{113, 105, 105, 113}, new int[]{417, 417, 433, 433}, 4);
                g2d.drawLine(108, 425, 123, 425); g2d.drawLine(118, 420, 123, 425); g2d.drawLine(118, 430, 123, 425);
                g2d.dispose();
            }
        };
        left.setPreferredSize(new Dimension(230, 500));
        left.setBackground(new Color(128, 64, 255)); left.setLayout(null);

        JLabel welcome = new JLabel("Welcome, Kumar", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 16)); welcome.setForeground(Color.WHITE);
        welcome.setBounds(10, 85, 210, 25); left.add(welcome);

        profileBtn = createSidebarNavButton("Profile Details", 130, false);
        timetableBtn = createSidebarNavButton("Time table", 185, true);
        coursesBtn = createSidebarNavButton("Course Enrolled", 240, false);
        left.add(profileBtn); left.add(timetableBtn); left.add(coursesBtn);
        add(left, BorderLayout.WEST);

        cardLayout = new CardLayout();
        card = new JPanel(cardLayout); card.setBackground(Color.WHITE);
        card.add(new ProfilePanel(), "ProfileView");
        card.add(new TimetablePanel(), "TimetableView");
        card.add(new CoursesEnrolledPanel(), "CoursesView");
        add(card, BorderLayout.CENTER);

        cardLayout.show(card, "ProfileView");
        updateSidebarButtonColors(profileBtn, true); updateSidebarButtonColors(timetableBtn, false); updateSidebarButtonColors(coursesBtn, false);

        profileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateSidebarButtonColors(profileBtn, true);
                updateSidebarButtonColors(timetableBtn, false);
                updateSidebarButtonColors(coursesBtn, false);
                cardLayout.show(card, "ProfileView");
            }
        });


        timetableBtn.addActionListener(e -> {
            updateSidebarButtonColors(profileBtn, false); updateSidebarButtonColors(timetableBtn, true); updateSidebarButtonColors(coursesBtn, false);
            cardLayout.show(card, "TimetableView");
        });
        coursesBtn.addActionListener(e -> {
            updateSidebarButtonColors(profileBtn, false); updateSidebarButtonColors(timetableBtn, false); updateSidebarButtonColors(coursesBtn, true);
            cardLayout.show(card, "CoursesView");
        });
    }

    private JButton createSidebarNavButton(String text, int yPos, boolean Active) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground()); g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
                g2d.setColor(getForeground());
                if (getText().contains("Profile")) {
                    g2d.fillOval(18, 8, 10, 10); Path2D.Double body = new Path2D.Double();
                    body.moveTo(11, 24); body.quadTo(23, 17, 35, 24); body.closePath(); g2d.fill(body);
                } else if (getText().contains("Time")) {
                    g2d.setStroke(new BasicStroke(2f)); g2d.drawRect(13, 8, 20, 16); g2d.drawLine(13, 13, 33, 13);
                    g2d.fillRect(17, 5, 3, 4); g2d.fillRect(29, 5, 3, 4);
                } else {
                    g2d.setStroke(new BasicStroke(2f)); g2d.drawRoundRect(13, 9, 20, 14, 2, 2); g2d.drawLine(23, 9, 23, 23);
                }
                g2d.dispose(); super.paintComponent(g);
            }
        };
        button.setBounds(15, yPos, 200, 35);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false); button.setBorderPainted(false); button.setContentAreaFilled(false);
        button.setHorizontalAlignment(SwingConstants.LEFT); button.setBorder(BorderFactory.createEmptyBorder(0, 48, 0, 0));
        updateSidebarButtonColors(button, Active); return button;
    }

    private void updateSidebarButtonColors(JButton btn, boolean isActive) {
        if (isActive) { btn.setBackground(Color.WHITE); btn.setForeground(new Color(128, 64, 255)); }
        else { btn.setBackground(new Color(145, 90, 255)); btn.setForeground(Color.LIGHT_GRAY); }
    }

    public static void main(String[] args) {
      StudentDashboard screen= new StudentDashboard();
      screen.setVisible(true);
    }

    public static class MinimalistPurpleScrollBarUI extends BasicScrollBarUI {
        @Override protected JButton createDecreaseButton(int orientation) { return createZeroSizeButton(); }
        @Override protected JButton createIncreaseButton(int orientation) { return createZeroSizeButton(); }
        private JButton createZeroSizeButton() { JButton b = new JButton(); b.setPreferredSize(new Dimension(0,0)); return b; }
        @Override protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(220, 220, 220)); g2.fillRoundRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height, 4, 4); g2.dispose();
        }
        @Override protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) return;
            Graphics2D g2 = (Graphics2D) g.create(); g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(128, 64, 255)); g2.fillRoundRect(thumbBounds.x, thumbBounds.y, thumbBounds.width, thumbBounds.height, 4, 4); g2.dispose();
        }
    }
}
class ProfilePanel extends JPanel {
    public ProfilePanel() {
        setLayout(null); setBackground(Color.WHITE);
        JLabel title = new JLabel("Profile Details", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24)); title.setForeground(new Color(128, 64, 255));
        title.setBounds(50, 20, 520, 35); add(title);

        int lx = 40; int fx = 175; int w = 405; int h = 35;
        add(createFormLabel("Full Name", lx, 80)); JTextField f1 = new FormRoundedTextField("Kumar Sangakkara"); f1.setBounds(fx, 80, w, h); add(f1);
        add(createFormLabel("Student ID", lx, 130)); JTextField f2 = new FormRoundedTextField("ET/2022/011"); f2.setBounds(fx, 130, w, h); add(f2);
        add(createFormLabel("Degree", lx, 180)); JTextField f3 = new FormRoundedTextField("Engineering Technology"); f3.setBounds(fx, 180, w, h); add(f3);
        add(createFormLabel("Email", lx, 230)); JTextField f4 = new FormRoundedTextField("kumars-et22011@stu.kln.ac.lk"); f4.setBounds(fx, 230, w, h); add(f4);
        add(createFormLabel("Mobile Number", lx, 280)); JTextField f5 = new FormRoundedTextField("0123456789"); f5.setBounds(fx, 280, w, h); add(f5);

        JButton saveBtn = new JButton("Save changes") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create(); g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground()); g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12)); g2d.dispose(); super.paintComponent(g);
            }
        };
        saveBtn.setBounds(115, 350, 390, 40); saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveBtn.setBackground(new Color(128, 64, 255)); saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false); saveBtn.setBorderPainted(false); saveBtn.setContentAreaFilled(false); add(saveBtn);
    }
    private JLabel createFormLabel(String name, int x, int y) {
        JLabel lbl = new JLabel(name); lbl.setFont(new Font("Arial", Font.BOLD, 13));
        lbl.setForeground(new Color(128, 64, 255)); lbl.setBounds(x, y, 130, 35); return lbl;
    }
    private static class FormRoundedTextField extends JTextField {
        public FormRoundedTextField(String text) {
            super(text); setOpaque(false); setFont(new Font("Arial", Font.PLAIN, 12));
            setForeground(Color.DARK_GRAY); setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create(); g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setColor(Color.WHITE); g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 10, 10)); super.paintComponent(g2d);
            g2d.setColor(new Color(128, 64, 255)); g2d.draw(new RoundRectangle2D.Float(0, 0, getWidth()-1, getHeight()-1, 10, 10)); g2d.dispose();
        }
    }
}

class TimetablePanel extends JPanel {
    public TimetablePanel() {
        setLayout(null); setBackground(Color.WHITE);
        JLabel title = new JLabel("Time table", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24)); title.setForeground(new Color(128, 64, 255));
        title.setBounds(50, 20, 520, 35); add(title);

        JPanel table = new JPanel(new GridBagLayout()); table.setBounds(35, 80, 520, 305);
        table.setBackground(new Color(128, 64, 255)); table.setBorder(BorderFactory.createLineBorder(new Color(128, 64, 255), 2));

        GridBagConstraints gbc = new GridBagConstraints(); gbc.fill = GridBagConstraints.BOTH; gbc.insets = new Insets(1, 1, 1, 1);
        String[] header = {"Time", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};

        for (int c = 0; c < 6; c++) {
            gbc.gridx = c; gbc.gridy = 0; gbc.weightx = 1.0; gbc.weighty = 1.0; table.add(createCell(header[c], true), gbc);
        }
        String[][] rows = {{"08.00", "OOP", "OOP", "OOP", "OOP", "OOP"}, {"10.00", "OOP", "OOP", "OOP", "OOP", "OOP"}};
        int row = 1;
        for (String[] r : rows) {
            for (int c = 0; c < 6; c++) {
                gbc.gridx = c; gbc.gridy = row; gbc.weightx = 1.0; gbc.weighty = 1.0; table.add(createCell(r[c], false), gbc);
            }
            row++;
        }
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 6; gbc.weightx = 1.0; gbc.weighty = 1.0;
        JLabel interval = new JLabel("Interval", SwingConstants.CENTER); interval.setOpaque(true);
        interval.setBackground(new Color(128, 64, 255)); interval.setForeground(Color.WHITE);
        interval.setFont(new Font("Arial", Font.BOLD, 14)); table.add(interval, gbc);

        gbc.gridwidth = 1; row++;
        String[][] rows2 = {{"01.00", "SE", "OOP", "SE", "SE", "SE"}, {"03.00", "SE", "OOP", "SE", "SE", "SE"}};
        for (String[] r : rows2) {
            for (int c = 0; c < 6; c++) {
                gbc.gridx = c; gbc.gridy = row; gbc.weightx = 1.0; gbc.weighty = 1.0; table.add(createCell(r[c], false), gbc);
            }
            row++;
        }
        add(table);
    }
    private JLabel createCell(String text, boolean header) {
        JLabel lbl = new JLabel(text, SwingConstants.CENTER); lbl.setOpaque(true); lbl.setBackground(Color.WHITE);
        lbl.setBorder(BorderFactory.createLineBorder(new Color(128, 64, 255), 1));
        if (header || text.matches("\\d\\d\\.\\d\\d")) {
            lbl.setForeground(new Color(128, 64, 255)); lbl.setFont(new Font("Arial", Font.BOLD, 12));
        } else {
            lbl.setForeground(Color.BLACK); lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        }
        return lbl;
    }
}

class CoursesEnrolledPanel extends JPanel {
    public CoursesEnrolledPanel() {
        setLayout(null); setBackground(Color.WHITE);
        JLabel title = new JLabel("Courses Enrolled", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24)); title.setForeground(new Color(128, 64, 255));
        title.setBounds(50, 20, 520, 35); add(title);

        JPanel table = new JPanel(new GridBagLayout()); table.setBackground(new Color(128, 64, 255));
        GridBagConstraints gbc = new GridBagConstraints(); gbc.fill = GridBagConstraints.BOTH; gbc.insets = new Insets(1, 1, 1, 1);
        String[] headers = {"Course code", "Course name", "Credits", "Grade"};

        for (int c = 0; c < 4; c++) {
            gbc.gridx = c; gbc.gridy = 0; gbc.weightx = (c == 0 || c == 1) ? 1.5 : 1.0; gbc.weighty = 0.0;
            JLabel cell = createGridCell(headers[c], true); cell.setPreferredSize(new Dimension(100, 40)); table.add(cell, gbc);
        }
        String[][] dataset = {
                {"ETEC 21062", "OOP", "2", "A+"}, {"ETEC 21052", "OOP", "2", "B"},
                {"ETEC 21042", "OOP", "2", "A"}, {"ETEC 21032", "OOP", "2", "D"},
                {"ETEC 21022", "OOP", "2", "C"}, {"ETEC 21012", "OOP", "2", "B"},
                {"ETEC 21072", "Data Structures", "3", "A"},
                {"ETEC 21082", "Web Dev", "2", "B+"},
                {"ETEC 21093", "Networking", "2", "A-"},
                {"ETEC 21102", "Database Systems", "3", "B"},
                {"ETEC 21112", "Software Eng", "3", "A+"},
                {"ETEC 21123", "UI/UX Design", "3", "A"}

        };
        int rowNum = 1;
        for (String[] record : dataset) {
            for (int colNum = 0; colNum < 4; colNum++) {
                gbc.gridx = colNum; gbc.gridy = rowNum; gbc.weightx = (colNum == 0 || colNum == 1) ? 1.5 : 1.0; gbc.weighty = 0.0;
                JLabel cell = createGridCell(record[colNum], false); cell.setPreferredSize(new Dimension(100, 38)); table.add(cell, gbc);
            }
            rowNum++;
        }

        JScrollPane scrollPane = new JScrollPane(table); scrollPane.setBounds(35, 80, 508, 305);
        scrollPane.setBackground(Color.WHITE); scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(128, 64, 255), 2)); add(scrollPane);

        JScrollBar outsideScrollBar = new JScrollBar(JScrollBar.VERTICAL);
        outsideScrollBar.setModel(scrollPane.getVerticalScrollBar().getModel());
        outsideScrollBar.setBounds(547, 80, 8, 305); outsideScrollBar.setBackground(Color.WHITE);
        outsideScrollBar.setUI(new StudentDashboard.MinimalistPurpleScrollBarUI()); add(outsideScrollBar);
    }

    private JLabel createGridCell(String content, boolean isHeader) {
        JLabel cellLabel = new JLabel(content, SwingConstants.CENTER); cellLabel.setOpaque(true);
        cellLabel.setBackground(Color.WHITE); cellLabel.setBorder(BorderFactory.createLineBorder(new Color(128, 64, 255), 1));
        if (isHeader) {
            cellLabel.setForeground(new Color(128, 64, 255)); cellLabel.setFont(new Font("Arial", Font.BOLD, 13));
        } else {
            if (content.startsWith("ETEC")) {
                cellLabel.setForeground(new Color(128, 64, 255)); cellLabel.setFont(new Font("Arial", Font.BOLD, 12));
            } else {
                cellLabel.setForeground(Color.DARK_GRAY); cellLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            }
        }
        return cellLabel;
    }
}