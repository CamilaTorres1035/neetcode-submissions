class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Character, Integer>[] filas = new HashMap[9];
        Map<Character, Integer>[] columnas = new HashMap[9];
        Map<Character, Integer>[] cajas = new HashMap[9];

        for (int i = 0; i < 9; i++) {
            filas[i] = new HashMap<>();
            columnas[i] = new HashMap<>();
            cajas[i] = new HashMap<>();
        }

        for (int r = 0; r < 9; r++){
            for (int c = 0; c < 9; c++){
                char num = board[r][c];

                if (num == '.'){
                    continue;
                }

                int indexBox = (r / 3) * 3 + (c / 3);

                if (filas[r].containsKey(num) ||
                    columnas[c].containsKey(num) ||
                    cajas[indexBox].containsKey(num)){
                        return false;
                }

                filas[r].put(num, 1);
                columnas[c].put(num, 1);
                cajas[indexBox].put(num, 1);
            }
        }

        return true;
    }
}
