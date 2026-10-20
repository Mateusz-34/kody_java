public class main {
    public static void main(String[] args) {
        Pesel p1 = new Pesel("67222186617");

        System.out.println(p1);
        System.out.println(p1.plec());
        System.out.println(p1.miesiacUrodzenia());
        System.out.println(p1.rokUrodzenia());
        System.out.println(p1.dataUrodzenia());
    }
}
