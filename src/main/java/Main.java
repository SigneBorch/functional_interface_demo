public class Main {
    public static void main(String[] args) {
        ConcatService service = new ConcatService("Hello", "World", "of", "Java");
        DelimiterConcatenator delimiterConcatenator = new DelimiterConcatenator("^");
        service.printConcatenation(delimiterConcatenator);

        service.printConcatenation((x)-> Integer.toString(x.length));
        service.printConcatenation();
    }
}
