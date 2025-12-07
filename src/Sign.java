public class Sign {
    private String message;
    private int width;
    public Sign(String message, int width){
        this.message = message;
        this.width = width;
    }
    public int numberOfLines(){
        int num = message.length() / width;
        if(message.length()%width >0)num++;
        return num;
    }
    public String getLines(){
        if(message.isEmpty())return null;
        StringBuilder result = new StringBuilder();
        int length =0;
        for (int i = 0; i < message.length(); i++) {
            if (length == width){
                result.append(";");
                length = 0;
            }
            result.append(message.charAt(i));
            length++;
        }
        return result.toString();
    }
}
