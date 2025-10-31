import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Bestillingsarkiv {
    private String filnavn;

    public Bestillingsarkiv(String filnavn) {
        this.filnavn = filnavn;
    }

    public void gemBestilling(Bestilling b) throws IOException {
        FileWriter fw = new FileWriter(filnavn, true);
        fw.write(b.toString() + "\n");
        fw.close();
    }

    public void visArkiv() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filnavn));
        String linje;
        System.out.println("\n--- Arkiv ---");
        while ((linje = br.readLine()) != null) {
            System.out.println(linje);
        }
        br.close();
    }
}