public class UrlShortener {



    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    public String encodeBase62(long id){
        if (id == 0)
            return String.valueOf(BASE62.charAt(0));
        StringBuilder result = new StringBuilder();
        while(id>0){
            result.append(BASE62.charAt((int)(id%BASE62.length())));
            id/=BASE62.length();
        }
        return result.reverse().toString();
    }
    public long decodeBase62(String shortCode){
        long id = 0;
        for(int i = 0; i < shortCode.length(); i++){
            char ch = shortCode.charAt(i);
            id = (id * 62) + BASE62.indexOf(ch);
        }

        return id;
    }







}
