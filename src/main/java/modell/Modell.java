package modell;

public class Modell {
    private String szoveg;


    public Modell(String szoveg) {
        this.szoveg = szoveg;
    }


    public String getSzoveg() {
        return szoveg;
    }

    @Override
    public String toString() {
        return "Modell{" +
                "szo='" + szoveg + '\'' +
                '}';
    }
}
