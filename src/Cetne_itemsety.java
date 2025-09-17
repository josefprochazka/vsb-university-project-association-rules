import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

/**
 * Created by Kazan on 28.02.2017.
 */
public class Cetne_itemsety {

    public String[][] tabulka_s = new String[6][5];

    private static int nacteniSouboru(String name, String[][] tabulka_s){

        try (BufferedReader file = new BufferedReader(new FileReader(name))) {
            String line;
            int count_lines = 1;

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
    private static int vypisTabulky (String [][]tabulka_s){

        for (int i = 0; i < tabulka_s.length; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(tabulka_s[i][j] + " ");
            }System.out.println();
        }System.out.println();
        return 0;
    }

    private static int vypisKombDvou(String tabulka_s[][]){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                int pocet_spolecnych = 0;
                for (int j = 1; j < 6; j++) {
                    if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1"))
                    {pocet_spolecnych++;}
                }

                Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b], pocet_spolecnych);
                shluky.add(poradi_v_listu,pomocny);
                poradi_v_listu++;
            }
        }

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            System.out.print("Kombinace: " + pomocny.getKombinace() + " se vyskytuje " + (int)pomocny.getCetnost_spolecne() + "x.");
            System.out.println(" To je " + (int)pomocny.getProcento_spolecne() + "%.");
        }
        System.out.println();
        return 0;
    }
    private static int vypisVhodnychKombDvou(String tabulka_s[][]){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                int pocet_spolecnych = 0;
                for (int j = 1; j < 6; j++) {
                    if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1"))
                    {pocet_spolecnych++;}
                }

                Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b], pocet_spolecnych);
                shluky.add(poradi_v_listu,pomocny);
                poradi_v_listu++;
            }
        }

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= 60)
            {
                System.out.print(pomocny.getKombinace() + "  ");
            }
            if(pomocny.getProcento_spolecne() == 100)
            {System.out.print(" ");}
        }System.out.println();

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= 60)
            {
                System.out.print((int)pomocny.getProcento_spolecne() + "% ");
            }
        }
        System.out.println();System.out.println();
        return 0;
    }

    private static int vypisKombTri(String tabulka_s[][]){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                for (int c = b + 1; c < 5; c++) {

                    int pocet_spolecnych = 0;
                    for (int j = 1; j < 6; j++) {
                        if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1") && tabulka_s[j][c].equals("1"))
                        {pocet_spolecnych++;}
                    }

                    Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b]+tabulka_s[0][c], pocet_spolecnych);
                    shluky.add(poradi_v_listu,pomocny);
                    poradi_v_listu++;
                }
            }
        }

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            System.out.print("Kombinace: " + pomocny.getKombinace() + " se vyskytuje " + (int)pomocny.getCetnost_spolecne() + "x.");
            System.out.println(" To je " + (int)pomocny.getProcento_spolecne() + "%.");
        }
        System.out.println();
        return 0;
    }
    private static int vypisVhodnychKombTri(String[][] tabulka_s){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                for (int c = b + 1; c < 5; c++) {

                    int pocet_spolecnych = 0;
                    for (int j = 1; j < 6; j++) {
                        if(tabulka_s[j][a].equals("1") && tabulka_s[j][b].equals("1") && tabulka_s[j][c].equals("1"))
                        {pocet_spolecnych++;}
                    }

                    Shluk pomocny = new Shluk(tabulka_s[0][a]+tabulka_s[0][b]+tabulka_s[0][c], pocet_spolecnych);
                    shluky.add(poradi_v_listu,pomocny);
                    poradi_v_listu++;
                }
            }
        }

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= 60)
            {
                System.out.print(pomocny.getKombinace() + "  ");
            }
            if(pomocny.getProcento_spolecne() == 100)
            {System.out.print(" ");}
        }System.out.println();

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= 60)
            {
                System.out.print((int)pomocny.getProcento_spolecne() + "%  ");
            }
        }
        System.out.println();System.out.println();
        return 0;
    }

    private static int vypisKombCtyr(String[][] tabulka_s){

        ArrayList<Shluk> shluky = new ArrayList<Shluk>();
        int poradi_v_listu = 0;

        for (int a = 0; a < 5; a++)
        {
            for (int b = a + 1; b < 5; b++)
            {
                for (int c = b + 1; c < 5; c++)
                {
                    for (int d = c + 1; d < 5; d++) {

                        int pocet_spolecnych = 0;
                        for (int j = 1; j < 6; j++) {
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
            System.out.print("Kombinace: " + pomocny.getKombinace() + " se vyskytuje " + (int)pomocny.getCetnost_spolecne() + "x.");
            System.out.println(" To je " + (int)pomocny.getProcento_spolecne() + "%.");
        }
        //System.out.println();
        return 0;
    }
    private static int vypisVhodnychKombCtyr(String[][] tabulka_s){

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
                        for (int j = 1; j < 6; j++) {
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
            if(pomocny.getProcento_spolecne() >= 60)
            {
                System.out.print(pomocny.getKombinace() + "  ");
                vypsano = true;
            }
            if(pomocny.getProcento_spolecne() == 100)
            {System.out.print(" ");}
        }System.out.println();

        for (int j = 0; j < shluky.size(); j++) {
            Shluk pomocny = shluky.get(j);
            if(pomocny.getProcento_spolecne() >= 60)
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


    public Cetne_itemsety(){

        nacteniSouboru("dataset21.csv",tabulka_s);
        vypisTabulky(tabulka_s);

        //vypisKombDvou(tabulka_s);
        vypisVhodnychKombDvou(tabulka_s);

        //vypisKombTri(tabulka_s);
        vypisVhodnychKombTri(tabulka_s);

        //vypisKombCtyr(tabulka_s);
        vypisVhodnychKombCtyr(tabulka_s);
    }
}
