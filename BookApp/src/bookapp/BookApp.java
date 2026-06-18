package bookapp;

public class BookApp {

    public static void main(String[] args) {
        // Form එක run කරන්න මේ code එක විතරක් තිබ්බම ඇති
        java.awt.EventQueue.invokeLater(() -> {
            new BookForm().setVisible(true);
        });
    }
    
}