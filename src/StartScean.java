import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class StartScean extends JFrame {
    private ImageIcon icon = new ImageIcon();
    private Image img = icon.getImage();
    private JTextField inputName = new JTextField();

    public StartScean() {
        setTitle("베이커리 카페 알바 게임");
        setSize(800, 600);
        setContentPane(new startPanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null); // 컴포넌트 수동 지정
        setResizable(false); // 윈도우 크기 고정
        setLocationRelativeTo(null); // 윈도우 화면 중앙 정렬

        setVisible(true);

    }

    class startPanel extends JPanel {
        // 배경 이미지
        @Override
        public void paintComponent(Graphics g) {
            g.drawImage(img, 0, 0, this.getWidth(), this.getHeight(), this); // this or null
        }
    }
}
