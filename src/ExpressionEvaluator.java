public class ExpressionEvaluator {
    // The three lines below this set up the variables so that it can go through charecter by charecter - MA

    private final String str; // sets the string as final so it cant be changed while it's reading it. -MA
    private int pos = -1; // Tracks the current position in the string. Starts at -1 so it reads the entire string everytime -MA
    private int ch; //stores the charecter code. Which in this case is numbers and symbols. -MA

    public ExpressionEvaluator(String str) {
        this.str = str;
    }


    public static double evaluate(String expression) {
        return new ExpressionEvaluator(expression).parse();
    } //creates a new instance of expressesion evaluator using the input of the string in the driver -MA

    private void nextChar() {
        ch = (++pos < str.length()) ? str.charAt(pos) : -1;
    } //Moves the position up till there is no str left. -MA

    //Function reads the current charecter then goes onto the next
    private boolean eat(int charToEat) {
        while (ch == ' ') nextChar();
        if (ch == charToEat) {
            nextChar();
            return true;
        }
        return false;
    }

    //if a charecter isn't its libaray of either the ch library or the symbols below throws a exception without stopping the program -MA
    public double parse() {
        nextChar();
        double x = parseExpression();
        if (pos < str.length()) {
            throw new RuntimeException("Unexpected character: " + (char) ch);
        }
        return x;
    }

    //Handles addition and subtraction when the symbols show up for it -MA
    private double parseExpression() {
        double x = parseTerm();
        for (;;) {
            if      (eat('+')) x += parseTerm();
            else if (eat('-')) x -= parseTerm();
            else return x;
        }
    }

    //Handles times and divide when the symbols show for it - MA
    private double parseTerm() {
        double x = parseFactor();
        for (;;) {
            if      (eat('*')) x *= parseFactor();
            else if (eat('/')) x /= parseFactor();
            else return x;
        }
    }

    //handles - or + signs right before a number without a space so -3 or +3 -MA
    private double parseFactor() {
        if (eat('+')) return +parseFactor();
        if (eat('-')) return -parseFactor();

        double x;
        int startPos = this.pos;

        //Desinged to handle brackets at the start of an expression so things like ((2+3) * -4) etc however this needs updating to handle brackets anywhere -MA
        if (eat('(')) {
            x = parseExpression();
            if (!eat(')')) throw new RuntimeException("Missing ')'");
        } else if ((ch >= '0' && ch <= '9') || ch == '.') {
            while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
            x = Double.parseDouble(str.substring(startPos, this.pos));
        } else {
            throw new RuntimeException("Unexpected character: " + (char) ch);
        }
        return x;
    }
}