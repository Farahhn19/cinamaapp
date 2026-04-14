import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

 class CinemaPremiumUI {

    static JFrame frame;
    static String movie="", time="";
    static ArrayList<String> seats=new ArrayList<>();
    static int price=5;

    public static void main(String[] args) {
        home();
    }


    static JPanel gradientPanel() {
        return new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color c1 = new Color(25, 0, 50);
                Color c2 = new Color(0, 120, 255);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }


    static void home(){
        frame = new JFrame("Cinema Premium");
        frame.setSize(450,550);

        JPanel panel = gradientPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("🎬 CINEMA");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setBounds(130,120,300,40);

        JButton start = createButton("Start Booking");
        start.setBounds(130,250,180,50);

        start.addActionListener(e -> movies());

        panel.add(title);
        panel.add(start);

        frame.setContentPane(panel);
        frame.setVisible(true);
    }


    static void movies(){
        JPanel panel = gradientPanel();
        panel.setLayout(null);

        JLabel label = createTitle("Choose Movie");

        String[] list = {"Avengers","Batman","Spider-Man"};

        int y=120;
        for(String m:list){
            JButton b = createButton("🎬 "+m);
            b.setBounds(100,y,240,50);

            b.addActionListener(e->{movie=m; times();});
            panel.add(b);
            y+=70;
        }

        panel.add(label);
        frame.setContentPane(panel);
        refresh();
    }


    static void times(){
        JPanel panel = gradientPanel();
        panel.setLayout(null);

        JLabel label = createTitle("Select Time");

        String[] t = {"3:00 PM","6:00 PM","9:00 PM"};

        int y=120;
        for(String ti:t){
            JButton b = createButton("⏰ "+ti);
            b.setBounds(100,y,240,50);

            b.addActionListener(e->{time=ti; seatsPage();});
            panel.add(b);
            y+=70;
        }

        panel.add(label);
        frame.setContentPane(panel);
        refresh();
    }


    static void seatsPage(){
        JPanel panel = gradientPanel();
        panel.setLayout(null);
        seats.clear();

        JLabel label = createTitle("Select Seats");

        JPanel grid = new JPanel();
        grid.setBounds(60,120,320,200);
        grid.setLayout(new GridLayout(4,4,10,10));
        grid.setOpaque(false);

        Random r = new Random();

        for(int i=1;i<=16;i++){
            JToggleButton s = new JToggleButton("S"+i);
            s.setFocusPainted(false);
            s.setBackground(new Color(255,255,255,180));

            if(r.nextInt(4)==0){
                s.setBackground(Color.RED);
                s.setEnabled(false);
            }

            s.addItemListener(e->{
                if(s.isSelected()){
                    s.setBackground(new Color(0,255,150));
                    seats.add(s.getText());
                }else{
                    s.setBackground(new Color(255,255,255,180));
                    seats.remove(s.getText());
                }
            });

            grid.add(s);
        }

        JButton next = createButton("Continue");
        next.setBounds(140,350,160,45);

        next.addActionListener(e->{
            if(seats.isEmpty()){
                JOptionPane.showMessageDialog(frame,"Select seats!");
            }else info();
        });

        panel.add(label);
        panel.add(grid);
        panel.add(next);

        frame.setContentPane(panel);
        refresh();
    }


    static void info(){
        JPanel panel = gradientPanel();
        panel.setLayout(null);

        JLabel label = createTitle("Your Info");

        JTextField name = createField();
        JTextField phone = createField();

        name.setBounds(120,150,200,40);
        phone.setBounds(120,210,200,40);

        panel.add(createLabel("Name:",80,150));
        panel.add(createLabel("Phone:",80,210));

        JButton confirm = createButton("Confirm");
        confirm.setBounds(140,300,160,45);

        confirm.addActionListener(e->{
            if(name.getText().isEmpty()||phone.getText().isEmpty()){
                JOptionPane.showMessageDialog(frame,"Fill all fields!");
            }else ticket(name.getText());
        });

        panel.add(label);
        panel.add(name);
        panel.add(phone);
        panel.add(confirm);

        frame.setContentPane(panel);
        refresh();
    }


    static void ticket(String user){
        JPanel panel = gradientPanel();
        panel.setLayout(null);

        int total = seats.size()*price;

        JTextArea area = new JTextArea(
                "🎬 CINEMA TICKET\n\n"+
                        "Name: "+user+
                        "\nMovie: "+movie+
                        "\nTime: "+time+
                        "\nSeats: "+seats+
                        "\nTotal: $"+total+
                        "\n\nEnjoy 🍿"
        );

        area.setBounds(80,100,280,250);
        area.setBackground(new Color(255,255,255,200));
        area.setFont(new Font("Segoe UI",Font.BOLD,14));

        JButton home = createButton("Home");
        home.setBounds(140,380,160,45);
        home.addActionListener(e->home());

        panel.add(area);
        panel.add(home);

        frame.setContentPane(panel);
        refresh();
    }


    static JButton createButton(String text){
        JButton b = new JButton(text);
        b.setBackground(new Color(0, 150, 255));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI",Font.BOLD,14));

        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                b.setBackground(new Color(0, 200, 255));
            }
            public void mouseExited(MouseEvent e) {
                b.setBackground(new Color(0, 150, 255));
            }
        });

        return b;
    }

    static JTextField createField(){
        JTextField f = new JTextField();
        f.setBackground(new Color(255,255,255,200));
        return f;
    }

    static JLabel createLabel(String t,int x,int y){
        JLabel l = new JLabel(t);
        l.setBounds(x,y,100,30);
        l.setForeground(Color.WHITE);
        return l;
    }

    static JLabel createTitle(String t){
        JLabel l = new JLabel(t);
        l.setBounds(120,50,250,30);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Segoe UI",Font.BOLD,22));
        return l;
    }

    static void refresh(){
        frame.repaint();
        frame.revalidate();
    }
}