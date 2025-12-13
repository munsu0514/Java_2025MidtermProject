import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class StartScean extends JFrame {
    private ImageIcon icon = new ImageIcon("startimg.png");
    private Image img = icon.getImage();
    private JTextField inputName = new JTextField();
    private JLabel Name = new JLabel();
    public GameFrame gameFrame;

    public StartScean() {
        setTitle("베이커리 카페 알바 게임");
        setSize(800, 600);
        setContentPane(new startPanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null); // 컴포넌트 수동 지정
        setResizable(false); // 윈도우 크기 고정
        setLocationRelativeTo(null); // 윈도우 화면 중앙 정렬

        inputName.setBounds(170, 170, 100 ,30);
        inputName.setBorder(new LineBorder(new Color(0xF6F1E5), 2));
        inputName.setFont(new Font("ITALIC", Font.BOLD, 18));

        inputName.setHorizontalAlignment(JTextField.CENTER);
        add(inputName);

        Name.setText("이름 : ");
        Name.setFont(new Font("ITALIC", Font.BOLD, 18));
        Name.setBounds(100, 170, 100 ,30);

        add(Name);

        JButton startButton = new JButton("시작!");
        startButton.setBounds(200, 300, 100, 30);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = inputName.getText();
                if (name.equals("")) { // 이름을 입력하지 않았다면
                    JOptionPane.showMessageDialog(StartScean.this, "이름을 입력해주세요!!");
                    inputName.requestFocus();
                    return;
                } else if (name.length() > 5) { // 5글자가 넘어가면 (게임 오버 창에서 5글자 이상은 프레임을 넘어감)
                    JOptionPane.showMessageDialog(StartScean.this, "최대 5글자입니다!!");
                    inputName.setText("");
                    inputName.requestFocus();
                    return;
                }
                gameFrame = new GameFrame(name);
                setVisible(false);
            }
        });


        add(startButton);


        setVisible(true);

    }

    class startPanel extends JPanel {
        // 배경 이미지
        @Override
        public void paintComponent(Graphics g) {
            g.drawImage(img, 0, 0, 850, this.getHeight(), this); // this or null
        }
    }
}
