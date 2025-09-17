/**
 * Created by Kazan on 28.02.2017.
 */
public class Shluk {

    String kombinace = "";
    int cetnost_spolecne = 0;
    double procento_spolecne = 0.0f;

    public double getProcento_spolecne() {
        return cetnost_spolecne * 100 / 5;
    }

    public void setProcento_spolecne(double procento_spolecne) {
        this.procento_spolecne = procento_spolecne;
    }

    public String getKombinace() {
        return kombinace;
    }

    public void setKombinace(String kombinace) {
        this.kombinace = kombinace;
    }

    public double getCetnost_spolecne() {
        return cetnost_spolecne;
    }

    public void setCetnost_spolecne(int cetnost_spolecne) {
        this.cetnost_spolecne = cetnost_spolecne;
    }

    public Shluk(String kombinace, int cetnost_spolecne){
        this.kombinace = kombinace;
        this.cetnost_spolecne = cetnost_spolecne;
    }
}
