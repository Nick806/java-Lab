/*

  Esercizio 2

  Argomento: Lettura e scrittura di file, gestione delle eccezioni, "tokenizzazione" di stringhe
  Scrivere un programma che

      Riceva dall'input standard due nomi di file di testo, uno in lettura ed uno in scrittura
      Apra in lettura il primo file e ne legga il contenuto
      Crei e apra in scrittura il secondo file
      Copi nel secondo file il contenuto del primo, opportunamente modificato in modo che tutte le parole abbiano la prima lettera maiuscola e le seguenti minuscole

  Provare il programma usando il file vispateresa.txt come file di input e creando (ad esempio) il file vispateresa2.txt in output.
  Approfondimento: modificare il programma in modo che riconosca come due parole distinte anche quelle separate da un apostrofo. Ad esempio, se il file in lettura contiene le parole

    LA vispA teresa AVEA tra l'erBETTa

  al termine dell'esecuzione il secondo file dovra` contenere il testo

    La Vispa Teresa Avea Tra L'Erbetta

  Suggerimento: studiare la documentazione di Scanner, e verificare che usando opportuni metodi e` possibile usare un insieme di caratteri delimitatori diverso da quello di default. 

*/

import java.util.Scanner;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Es2 {
  public static void main(String[] args) throws IOException {

    Scanner scanner = new Scanner(System.in);

    System.out.println("Inserisci input file name:");
    String inputFileName = scanner.nextLine();

    System.out.println("Inserisci output file name:");
    String outputFileName = scanner.nextLine();

    System.out.printf("Copia del testo dal file \"%s\", al file \"%s\" \n", inputFileName, outputFileName);

    FileReader reader = new FileReader(inputFileName);
    PrintWriter writer = new PrintWriter(outputFileName);

    Scanner inFile = new Scanner(reader);

    while (inFile.hasNext()) {
      String s = inFile.next();
      String s1 = s.substring(0, 1).toUpperCase();
      String s2 = s.substring(1).toLowerCase();

      writer.print(s1 + s2 + " ");
    }

    reader.close();
    writer.close();
    inFile.close();

    System.out.println("FINITO");

    scanner.close();
  }
}
