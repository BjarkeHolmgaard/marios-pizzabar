public class Pizza {
    private int nr;
    private String navn;

    public Pizza(int nr, String navn) {
        this.nr = nr;
        this.navn = navn;
    }

    public String toString() {
        return nr + ". " + navn;
    }
}