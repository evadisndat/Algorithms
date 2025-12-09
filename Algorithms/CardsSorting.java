package Algorithms;
//read n, read n card lines(split by comma,trim spaces,store in class)
//read sorting priority
//sort all cards compares first field,if even then go to next
//print only name



public class CardsSorting {

    static class Card {
        String name;
        int id;
        String type;
        String subtype; //can be empty
        String date;
    }

    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt();     //count how many cards
        Card[] cards = new Card[n];

        for (int i = 0; i < n; i++) {
            Card c = new Card();

            String word = io.getWord(); //read name
            c.name = word;
            while (!word.endsWith(",")) {
                word = io.getWord();
                c.name += " " + word;
            }
            c.name = c.name.substring(0, c.name.length()-1); //no comma at end

            String idWord = io.getWord();
            idWord = idWord.replace(",", "");
            c.id = Integer.parseInt(idWord);

            String typeWord = io.getWord();
            String typeText = typeWord;
            while (!typeWord.endsWith(",")) {
                typeWord = io.getWord();
                typeText += " " + typeWord;
            }
            typeText = typeText.substring(0,typeText.length()-1); 

            c.type = typeText;
            c.subtype = "";
            if (typeText.contains("-")) {
                String[] parts = typeText.split("-");
                c.type = parts[0].trim();
                c.subtype = parts[1].trim();
            }

            c.date = io.getWord();

            cards[i] = c;
        }

        String[] sortOrder = new String[4];
        for (int i = 0; i < 4; i++) {
            sortOrder[i] = io.getWord();
        }

        sort(cards, sortOrder);

        for (int i = 0; i < n; i++) {
            io.println(cards[i].name);
        }

        io.close();
    }

    static void sort(Card[] a, String[] sortOrder) {
        int N = a.length;
        for (int i = 0; i < N; i++) {
            int min = i;
            for (int j = i + 1; j < N; j++) {
                if (less(a[j], a[min], sortOrder)) min = j;
            }
            exch(a, i, min);
        }
    }

    static boolean less(Card x, Card y, String[] sortOrder) {
        return compare(x, y, sortOrder) < 0; 
    }

    static void exch(Card[] a, int i, int j) {
        Card temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    static int compare(Card a, Card b, String[] order) {
        for (int i = 0; i < 4; i++) {
            String key = order[i];
            int cmp = 0;

            if (key.equals("nafn")) cmp = a.name.compareTo(b.name);
            if (key.equals("id")) cmp = a.id - b.id;
            if (key.equals("dagsetning")) cmp = a.date.compareTo(b.date);
            if (key.equals("flokkur")) cmp = rank(a.type, a.subtype) - rank(b.type, b.subtype);

            if (cmp != 0) return cmp;
        }
        return 0;
    }

    static int rank(String type, String subtype) {
        String key = type + "-" + subtype;
        String[] order = {
            "Skrimsli-Venjulegt","Skrimsli-Ahrifa","Skrimsli-Bodunar",
            "Skrimsli-Samruna","Skrimsli-Samstillt","Skrimsli-Thaeo",
            "Skrimsli-Penduls","Skrimsli-Tengis",
            "Galdur-Venjulegur","Galdur-Bunadar","Galdur-Svida",
            "Galdur-Samfelldur","Galdur-Bodunar","Galdur-Hradur",
            "Gildra-Venjuleg","Gildra-Samfelld","Gildra-Mot",
            "Annad-"
        };
        for (int i = 0; i < order.length; i++) {
            if (order[i].equals(key)) return i;
        }
        return 999;
    }
}
