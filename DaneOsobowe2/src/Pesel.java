public class Pesel {
    private String pesel = "";

    public Pesel (String pesel){
        if (pesel.length() != 11){
            throw new RuntimeException("Niepoprawna dlugosc");
        }
        for (int i = 0; i < pesel.length(); i++){
            if (pesel.charAt(i) < '0' || pesel.charAt(i) > '9'){
                throw new RuntimeException("Niepoprawny znak w peselu");
            }
        }
        if (!czyPoprawnyPesel(pesel)) {
            throw new RuntimeException("Niepoprawna suma kontrolna");
        }
        this.pesel = pesel;
    }


    public String toString(){
        return pesel;
    }

    public char plec(){
        if ((pesel.charAt(9) - '0') % 2 == 1) {
            return 'M';
        } else {
            return 'K';
        }
    }

    public int miesiacUrodzenia(){
        int miesiac = ((pesel.charAt(2)-'0')*10)+(pesel.charAt(3)- '0') ;

        if(miesiac > 80){
            return  miesiac - 80;
        }

        if(miesiac > 60){
            return miesiac - 60;
        }

        if(miesiac > 40){
            return miesiac - 40;
        }

        if(miesiac > 20){
            return miesiac - 20;
        }

        return miesiac;
    }

    public int rokUrodzenia(){
        int koncowkaRoku = ((pesel.charAt(0)-'0')*10)+(pesel.charAt(1)- '0');
        switch (pesel.charAt(2)){
            case '0','1':
                return 1900 + koncowkaRoku;
            case '2','3':
                return 2000 + koncowkaRoku;
            case '4','5':
                return 2100 + koncowkaRoku;
            case '6','7':
                return 2200 + koncowkaRoku;
            case '8','9':
                return 1800 + koncowkaRoku;
        }
        return 0;
    }

    public int dzienUrodzenia(){
        return ((pesel.charAt(4)-'0')*10)+(pesel.charAt(5)- '0');
    }

    public String dataUrodzenia(){
        if(miesiacUrodzenia() < 10) {
            return dzienUrodzenia() + " - 0" + miesiacUrodzenia() + " - " + rokUrodzenia();
        }
        return dzienUrodzenia() + " - " + miesiacUrodzenia() + " - " + rokUrodzenia();
    }

    private static boolean czyPoprawnyPesel(String pesel){
        int []tablicaCyfr = new int[11];

        for (int i = 0; i < 11; i++){
            tablicaCyfr[i] = pesel.charAt(i) - '0';
        }

        int suma = tablicaCyfr[0] + tablicaCyfr[1] * 3 + tablicaCyfr[2] * 7 + tablicaCyfr[3] * 9
                + tablicaCyfr[4] + tablicaCyfr[5] * 3 + tablicaCyfr[6] * 7 + tablicaCyfr[7] * 9
                + tablicaCyfr[8] + tablicaCyfr[9] * 3;

        suma = suma % 10;
        suma = 10 - suma;

        if (suma == tablicaCyfr[10]){
            return true;
        } else {
            return false;
        }
    }
}
