public class Main {
    public static void main(String[] args) {
        // Run on Event Dispatch Thread for Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
