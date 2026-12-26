package strafer;

/** The few texts that are in the code. Those in pictures are translated by tools/english.py. */
class English {
    private static final String[][] WORDS = {
        {"Sparge 50 asteroizi sa avansezi", "Destroy 50 asteroids to move on"},
        {"Asteroizi distrusi:", "Destroyed:"},
        {"Vieti ramase:", "Lives left:"},
        {"Apasa P pentru a pune pauza", "Press P to pause"},
        {"Apasa P pentru a opri jocul", "Press P to pause"},
        {"Fugi!!!", "Run!!!"},
        {"Viata", "Life"},
    };

    static String translate(String text) {
        for (String[] w : WORDS) if (text.contains(w[0])) return text.replace(w[0], w[1]);
        return text;
    }
}
