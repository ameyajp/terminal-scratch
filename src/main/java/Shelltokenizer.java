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
            else if (input.charAt(i) == '\\') {

    // SINGLE QUOTES → backslash is literal
    if (inSingleQuotes) {
        currentToken.append('\\');
        continue;
    }

    // DOUBLE QUOTES → special rules
    if (inDoubleQuotes) {
        if (i + 1 < input.length()) {
            char next = input.charAt(i + 1);

            // Only escape these
            if (next == '\\' || next == '"' || next == '$' || next == '`') {
                currentToken.append(next);
                i++;
                continue;
            } else {
                // Backslash stays
                currentToken.append('\\');
                continue;
            }
        }
    }

    // OUTSIDE QUOTES → escape everything
    if (i + 1 < input.length()) {
        currentToken.append(input.charAt(i + 1));
        i++;
        continue;
    }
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