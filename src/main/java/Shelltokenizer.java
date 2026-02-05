import java.util.*;

class Shelltokenizer {
    public static List<String> tokenize(String input){
        List<String> tokens=new ArrayList<>();

        boolean inDoubleQuotes = false;
        boolean inSingleQuotes = false;
        boolean escaping = false;
        StringBuilder currentToken = new StringBuilder();

        for(int i=0;i<input.length();i++){

            if(escaping){
                currentToken.append(input.charAt(i));
                escaping=false;
            }
            else if(input.charAt(i)=='\\' && !inSingleQuotes && !inDoubleQuotes){
                escaping=true;
            }
            else if(input.charAt(i)=='"' && !inSingleQuotes){
                inDoubleQuotes = !inDoubleQuotes;
            }
            else if(input.charAt(i)=='\'' && !inDoubleQuotes){
                inSingleQuotes = !inSingleQuotes;
            }
            else if(Character.isWhitespace(input.charAt(i)) && !inDoubleQuotes && !inSingleQuotes){
                if(currentToken.length()>0){
                    tokens.add(currentToken.toString());
                    currentToken.setLength(0);
                }
            }
            else{
                currentToken.append(input.charAt(i));
            }
        }
        if(currentToken.length()>0){
            tokens.add(currentToken.toString());
        }
        return tokens;
    }
}