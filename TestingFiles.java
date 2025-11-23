import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class TestingFiles{

    public static void printDoubleMatrix(double[][] m){
        for (int i=0; i<m.length; i++){
            for (int j=0; j<m[0].length; j++){
                System.out.printf("%10.4f ", m[i][j]);
            }
            System.out.println();
        }
    }
    // Convierte matriz double en arreglo de líneas para escribir archivo
    public static String[] matrixToStringArray(double[][] m){
        String[] texto = new String[m.length];
        for (int i=0; i<m.length; i++){
            String linea = "";
            for (int j=0; j<m[0].length; j++){
                linea += String.format("%.4f ", m[i][j]);
            }
            texto[i] = linea.trim();
        }
        return texto;
    }

    public static void crearArchivo(String fileName, String[] contenido){
        try{
            FileWriter file = new FileWriter("C:\\archivos\\" + fileName);
            PrintWriter writer = new PrintWriter(file);

            for (String linea : contenido)
                writer.println(linea);

            file.close();
            System.out.println("Archivo creado en C:\\archivos\\");
        }catch(Exception e){
            System.out.println("Error al crear archivo: " + e.toString());
        }
    }

    public static void main(String[] args) throws IOException{
        Files files = new Files(); 
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        String[] lineas;
        double[][] matriz;
        double[][] inversa;
        String[] textoInversa;

        System.out.println("--------------------------------------");
        System.out.println("Programa que lee una matriz desde archivo");
        System.out.print("Escribe el nombre del archivo a leer: ");

        fileName = bufer.readLine();
        lineas = files.fileToStringArray(fileName);

        matriz = MatrizInversa.convertir(lineas);

        System.out.println("\nContenido de la matriz:");
        printDoubleMatrix(matriz);

        inversa = MatrizInversa.inversa(matriz);

        System.out.println("\nMatriz inversa:");
        printDoubleMatrix(inversa);

        textoInversa = matrixToStringArray(inversa);

        System.out.print("\nNombre del archivo donde guardar la matriz inversa: ");
        fileName = bufer.readLine();

        crearArchivo(fileName, textoInversa);
    }
}
