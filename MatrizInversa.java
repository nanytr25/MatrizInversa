public class MatrizInversa {

    // Convierte un arreglo de Strings con espacios en matriz numérica
    public static double[][] convertir(String[] lineas) {
        int n = lineas.length;
        double[][] matriz = new double[n][n];

        for (int i = 0; i < n; i++) {
            String[] valores = lineas[i].trim().split("\\s+");
            for (int j = 0; j < n; j++) {
                matriz[i][j] = Double.parseDouble(valores[j]);
            }
        }

        return matriz;
    }

    public static void imprimirMatriz(double[][] m) {
        for (double[] fila : m) {
            for (double v : fila) {
                System.out.printf("%10.4f ", v);
            }
            System.out.println();
        }
    }
    // Método Gauss-Jordan
    public static double[][] inversa(double[][] A) {
        int n = A.length;
        double[][] aug = new double[n][2*n];

        for (int i=0; i<n; i++){
            for (int j=0; j<n; j++){
                aug[i][j] = A[i][j];
            }
            aug[i][i+n] = 1;
        }

        for (int i=0; i<n; i++){
            double pivote = aug[i][i];
            if (pivote == 0){
                throw new ArithmeticException("La matriz no tiene inversa");
            }


            for (int j=0; j<2*n; j++){
                aug[i][j] /= pivote;
            }


            for (int k=0; k<n; k++){
                if (k != i){
                    double factor = aug[k][i];
                    for (int j=0; j<2*n; j++){
                        aug[k][j] -= factor * aug[i][j];
                    }
                }
            }
        }

        double[][] inv = new double[n][n];
        for (int i=0; i<n; i++){
            for (int j=0; j<n; j++){
                inv[i][j] = aug[i][j+n];
            }
        }

        return inv;
    }
}
