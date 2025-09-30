public class ConcatService{

    private String[] strings;

    private StringConcatenator defaultConcatenator = (x) -> {
        StringBuilder stringBuilder = new StringBuilder();
        for(String str : x){
            stringBuilder.append(str);
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    };
    public ConcatService(String... strings){
        this.strings = strings;
    }

    public void printConcatenation(){
        printConcatenation(defaultConcatenator);
    }

    public void printConcatenation(StringConcatenator stringConcatenator){
        System.out.println("=============================");
        System.out.println(stringConcatenator.concatenate(strings));
        System.out.println("=============================");
    }
}
