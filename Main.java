import java.awt.Dimension;
public class Main {
    public static void main(String[] args) {
        Vue v = new Vue();
        v.setPreferredSize(new Dimension(400, 400));
        v.show();
        v.pack();
}
}