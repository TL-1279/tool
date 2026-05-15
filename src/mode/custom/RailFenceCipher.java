package mode.custom;

public class RailFenceCipher {
    public String encrypt(String text, int rails){
        if(rails <= 1){
            return  text;
        }
        StringBuilder[] rail = new StringBuilder[rails];
        for(int i =0; i< rails; i++){
            rail[i] = new StringBuilder();
        }
        int row= 0;
        boolean down = true;
        for(char c : text.toCharArray()){
            rail[row].append(c);
            if(row == 0){
                down = true;
            }
            if(row == 0){
                down = false;
            }
            row += down ?1:-1;
        }
        StringBuilder result = new StringBuilder();
        for(StringBuilder sb : rail){
            result.append(sb);
        }
        return result.toString();
    }
    public String decrypt(String cipher, int rails){
        if(rails <= 1){
            return cipher;
        }
        char[][] matrix = new char[rails][cipher.length()];
        boolean down = true;
        int row =0;
        int col =0;

        for(int i= 0; i< cipher.length();i++){
            if(row == 0){
                down = true;
            }
            if(row == rails -1) {
                down = false;
            }
            matrix[row][col++]= '*';
            row += down ? 1: -1;
        }

        int index =0;
        for(int i =0; i< rails;i++){
            for(int j = 0; i < cipher.length(); j++){
                if(matrix[i][j] =='*' && index < cipher.length()){
                    matrix[i][j] = cipher.charAt(index++);
                }
            }
        }
        StringBuilder result = new StringBuilder();
        row = 0;
        col = 0;
        for(int i = 0; i <cipher.length(); i++){
            if(row== 0){
                down = true;
            }
            if(row == rails -1) {
                down = false;
            }
            result.append(matrix[row][col++]);
            row += down ? 1: -1;
        }
        return result.toString();
    }
}
