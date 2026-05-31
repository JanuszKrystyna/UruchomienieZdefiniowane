import javax.swing.*;

class OknoStartowe extends JFrame {
    public OknoStartowe(String tytul, int x, int y) {
        setTitle(tytul);
        setSize(x,y);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

public class UruchomienieZdefiniowane {
    public static void main(String[] args) {
        OknoStartowe okno = new OknoStartowe("Tytul", 800, 600);

        okno.setVisible(true);
    }
}

/*
Zadanie 3: UruchomienieZdefiniowane.
Napisz aplikację, która tworzy obiekt ramki (nazwij klasę np. OknoStartowe) wewnątrz
metody main i ustawia jej tytuł, rozmiar 800x600 oraz wyśrodkowuje ją, a następnie
używa metody setVisible(true).

 */