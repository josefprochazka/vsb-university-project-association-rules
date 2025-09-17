import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * Created by Kazan on 07.03.2017.
 */
public class Confidence {

    String nazev = "dataset22.csv"; // nazev souboru
    public String[][] tabulka_s;
    int confidence = 60; // zde nastavuji hodnotu confidence

    private static int pocetRadku(String name){
        int count_lines = 0;
        try (BufferedReader file = new BufferedReader(new FileReader(name))) {
            String line;
            while ((line = file.readLine()) != null) {
                count_lines++;
            }
            file.close();
        } catch (Exception e) {
            System.err.println("Chyba pri cteni ze souboru.");
        }
        return count_lines;
    }
    private static int pocetSloupcu(String name){

        String line;
        int pocet_sloupcu = 0;

        try (BufferedReader file = new BufferedReader(new FileReader(name))) {
            while ((line = file.readLine()) != null) {
                String[] slova = line.split(",");
                pocet_sloupcu = slova.length;
                break;
            }
            file.close();
        } catch (Exception e) {
            System.err.println("Chyba pri cteni ze souboru.");
        }
        return pocet_sloupcu;
    }

    private static int nacteniSouboru(String name, String[][] tabulka_s){

        int count_lines = 1;

        try (BufferedReader file = new BufferedReader(new FileReader(name))) {
            String line;

            tabulka_s[0][0] = "A";
            tabulka_s[0][1] = "B";
            tabulka_s[0][2] = "C";
            tabulka_s[0][3] = "D";
            tabulka_s[0][4] = "E";

            while ((line = file.readLine()) != null) {
                String[] slova = line.split(",");
                for (int i = 0; i < slova.length; i++) {
                    tabulka_s[count_lines][i] = slova[i];
                }
                count_lines++;
            }
            file.close();

        } catch (Exception e) {
            System.err.println("Chyba pri cteni ze souboru.");
        }

        return 0;
    }
    private static int vypisTabulky (String [][]tabulka_s, int pocet_sloupcu){

        for (int i = 0; i < tabulka_s.length; i++) {
            for (int j = 0; j < pocet_sloupcu; j++) {
                System.out.print(tabulka_s[i][j] + " ");
            }System.out.println();
        }System.out.println();
        return 0;
    }

    private static int confidenceDvojic(String tabulka_s[][], int confidence, int pocet_radku){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                int pocet_spolecnych = 0;
                for (int j = 1; j < pocet_radku+1; j++) {
                    if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1"))
                    {pocet_spolecnych++;}
                }

                Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b], pocet_spolecnych);
                shluky.add(poradi_v_listu,pomocny);
                poradi_v_listu++;
            }
        }

        for (int j = 0; j < shluky.size(); j++)
        {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= confidence)
            {
                System.out.print("Asociacni pravidla ");
                for (int i = 0, k = 1; i < pomocny.getKombinace().length(); i++, k--) {
                    System.out.print(pomocny.getKombinace().charAt(i) + "->" + pomocny.getKombinace().charAt(k));
                    if(i != pomocny.getKombinace().length() - 1)
                    {System.out.print(", ");}
                }
                System.out.println(" plati s hodnotou confidence: " + (int)pomocny.getProcento_spolecne() + "% ");
            }
        }
        System.out.println();

        return 0;
    }
    private static int confidenceTrojic(String[][] tabulka_s, int confidence, int pocet_radku){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                for (int c = b + 1; c < 5; c++) {

                    int pocet_spolecnych = 0;
                    for (int j = 1; j < pocet_radku; j++) {
                        if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1") && tabulka_s[j][c].equals("1"))
                        {pocet_spolecnych++;}
                    }

                    Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b]+tabulka_s[0][c], pocet_spolecnych);
                    shluky.add(poradi_v_listu,pomocny);
                    poradi_v_listu++;
                }
            }
        }

        for (int j = 0; j < shluky.size(); j++)
        {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= confidence) // zde menim hodnotu confidence
            {
                System.out.print("Asociacni pravidla ");
                for (int i = 0, k = 1; i < pomocny.getKombinace().length(); i++, k++) {
                    if(k == 3)
                    {k = 0;}
                    System.out.print(pomocny.getKombinace().charAt(i) + "" + pomocny.getKombinace().charAt(k) + "->" + pomocny.getKombinace().charAt(i));
                    if(i != pomocny.getKombinace().length() - 1)
                    {System.out.print(", ");}
                }
                System.out.println(" plati s hodnotou confidence: " + (int)pomocny.getProcento_spolecne() + "% ");
            }
        }

        return 0;
    }
    private static int confidenceCtveric(String[][] tabulka_s, int confidence, int pocet_radku){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;
        boolean vypsano = false;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                for (int c = b + 1; c < 5; c++)
                {
                    for (int d = c + 1; d < 5; d++) {

                        int pocet_spolecnych = 0;
                        for (int j = 1; j < pocet_radku; j++) {
                            if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1") && tabulka_s[j][c].equals("1") && tabulka_s[j][d].equals("1"))
                            {pocet_spolecnych++;}
                        }

                        Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b]+tabulka_s[0][c]+tabulka_s[0][d], pocet_spolecnych);
                        shluky.add(poradi_v_listu,pomocny);
                        poradi_v_listu++;
                    }
                }
            }
        }

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= confidence)
            {
                System.out.print(pomocny.getKombinace() + "  ");
                vypsano = true;
            }
            if(pomocny.getProcento_spolecne() == 100)
            {System.out.print(" ");}
        }System.out.println();

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= confidence)
            {
                System.out.print((int)pomocny.getProcento_spolecne() + "% ");
            }
        }

        if(!vypsano)
        {
            System.out.println("Pro vypis ctveric nebyly nalezeny vhodne shluky.");
        }
        else
        {System.out.println();}

        return 0;
    }

    public Confidence(){

        tabulka_s = new String[pocetRadku(nazev)+1][pocetSloupcu(nazev)];
        nacteniSouboru(nazev, tabulka_s);
        vypisTabulky(tabulka_s, pocetSloupcu(nazev));

        confidenceDvojic(tabulka_s, confidence, pocetRadku(nazev));
        confidenceTrojic(tabulka_s, confidence, pocetRadku(nazev));
        confidenceCtveric(tabulka_s, confidence, pocetRadku(nazev));
    }
}
