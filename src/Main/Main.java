
package Main;
import View.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import com.formdev.flatlaf.FlatLightLaf;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            System.err.println("Gagal Mengambil FlatLaf" + e.getMessage());
        }
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}