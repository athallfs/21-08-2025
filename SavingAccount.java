 
    import javax.swing.*;
import java.awt.*;

public class Congratulation {
    public static void main(String[] args) {
        // Membuat frame
        JFrame frame = new JFrame("Tulisan Bold Ukuran 50");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 300);

        // Membuat label dengan teks
        JLabel label = new JLabel("Halo cina", SwingConstants.CENTER);

        // Mengatur font: nama font, gaya bold, ukuran 50
        Font font = new Font("Serif", Font.BOLD, 50);
        label.setFont(font);

        // Menambahkan label ke frame
        frame.add(label);

        // Menampilkan frame
        frame.setVisible(true);
    }
}

