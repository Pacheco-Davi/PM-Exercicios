public class Criptografia {
    private String codigo;
    private String Matriz[][];
    public String codigoCriptografado;

    public Criptografia(String codigo) {
        this.codigo = codigo;
        criaMatriz();
    }
  //criar e embaralhar Matriz
    private void criaMatriz() {
        int length = codigo.length();
        int rows = length / 5 + (length % 5 == 0 ? 0 : 1);
        Matriz = new String[rows][5];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < 5; j++) {
                int index = i * 5 + j;
                if (index < length) {
                    Matriz[i][j] = String.valueOf(codigo.charAt(index));
                } else {
                    Matriz[i][j] = "";
                }
            }
        }
        concatenaMatriz();
    }
  //concatenar a Matriz
    private String concatenaMatriz() {
        StringBuilder sb = new StringBuilder();
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < Matriz.length; i++) {
                sb.append(Matriz[i][j]);
            }
        }
        codigoCriptografado = sb.toString();
        return codigoCriptografado;
    }
}
