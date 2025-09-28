import javax.swing.SwingUtilities;
import com.catedraverde.vista.LoginFrame;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { new LoginFrame().setVisible(true); });
    }
}
