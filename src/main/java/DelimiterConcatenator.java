public class DelimiterConcatenator implements StringConcatenator{

    private String delimiter;

    public DelimiterConcatenator(String delimiter){
        this.delimiter =delimiter;
    }
    @Override
    public String concatenate(String... strings) {
        StringBuilder builder = new StringBuilder(delimiter);
        for(String string : strings){
            builder.append(string);
            builder.append(delimiter);
        }
        return builder.toString();
    }


}
