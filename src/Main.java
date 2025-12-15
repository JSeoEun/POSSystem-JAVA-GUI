public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Store store = new Store();
                Register register = store.getRegister();
                ProcessSaleJFrame frame = new ProcessSaleJFrame(register);
                frame.setVisible(true);
            }
        });
    }
}
