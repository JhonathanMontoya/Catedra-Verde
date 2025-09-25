import javax.swing.SwingUtilities;
import src.main.java.com.catedraverde.vista.LoginFrame;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { new LoginFrame().setVisible(true); });
    }
}
