//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

      // === Manejo de Object String en Java ===

      //String literal (usa el String Pool)
      String x1 = "Hola";
      String x2 = "Hola";
      System.out.println("s1 == s2 -> " + (x1 == x2)); //true -> ambos apuntan el mismo oobjeto en el String Poll

      //String creado con new (nuevo objeto en memoria heap)
      String x3 = new String("Hola");
      System.out.println("s1 == s3 -> " + (x1 == x3)); //false -> diferente referencia
      System.out.println("s1.equals(s3) -> " + x1.equals(x3)); //true -> contenido igual

      //Inmutabilidad de String
      String texto = "Java";
      texto.concat("es genial"); //no modifico el original
      System.out.println("\nTexto original (inmutable): " + texto); //sigue siendo "Java"
      texto = texto.concat("es genial"); //reasignación de valor en memoria
      texto += "es genial +++"; // reasignación de valor en memoria
      texto += "en web"; // reasignación de valor en memoria
      texto += " y en aplicación"; // reasignación de valor en memoria
      texto += "de escritorio"; // reasignación de valor en memoria
      texto = texto.replace("+++", "fff");
      System.out.println("Texto reasignado: " + texto); //ahora si tiene el nuevo valor

      //Problema de concatenación en bucles
      String concatMal = "";
      for (int i = 0; i < 5; i++){
          concatMal += i + " "; //crea un nuevo objeto String en cada iteración
      }
      System.out.println("\nConcatenación ineficiente: " + concatMal);

      //Uso correcto de StringBuilder (mutable)
      StringBuilder sb = new StringBuilder();
      for (int i = 0; i < 5; i++){
          sb.append(i).append(" ").append(" hola").append("como estas? ")
                  .append("c")
                  .append("v");
        }
      System.out.println("Concatenación eficiente con StringBuilder: " + sb.toString());

      //Comparación de rendimiento (ejemplo básico)
      long inicio1 = System.nanoTime();
      String test1 = "";
      for (int i = 0; i < 1000; i++){
          test1 += i; //mala práctica
      }
      long fin1 =System.nanoTime();

      long inicio2 = System.nanoTime();
      StringBuilder test2 = new StringBuilder();
      for (int i = 0; i < 1000; i++){
            test2.append(i);
        }
      long fin2 = System.nanoTime();

      System.out.println("\nTiempo cocatenación con String (ns): " + (fin1 - inicio1));
      System.out.println("Tiempo concatenación con StringBuilder (ns): " + (fin2 - inicio2));

      //StringBuffer (similar a StringBuilder pero sincronizado -> seguro en hilos)
      StringBuffer sbf = new StringBuffer("Thread-Safe");
      sbf.append("pero más lento");
      System.out.println("\nUso de StringBuffer: " + sbf);

      // === Ejercicio String Pool y Heap ===

      //Declaración de Strings
      String s1 = "Java";
      String s2 = "Java";
      String s3 = new String("Java");
      String s4 = new String("Java");
      String s5 = new String("Java").intern();

      //Comparaciones con ==
      System.out.println("s1 == s2 -> " + (s1 == s2));//Pool
      System.out.println("s1 == s3 -> " + (s1 == s3));//Heap vs Pool
      System.out.println("s3 == s4 -> " + (s3 == s4));//Heap distintos
      System.out.println("s1 == s5 -> " + (s1 == s5));// Pool después de intern()

      //Comparaciones con equals()
      System.out.println("\ns1.equals(s2) -> " + s1.equals(s2));
      System.out.println("\ns1.equals(s3) -> " + s1.equals(s3));
      System.out.println("\ns1.equals(s4) -> " + s3.equals(s4));
      System.out.println("\ns1.equals(s5) -> " + s1.equals(s5));

      //Reasignación y concatenación
      s3 = s3 + " Programming"; //crea un nuevo onjeto
      System.out.println("\nDespués de concatenar s3: " + s3);
      System.out.println("s3 == s4 -> " + (s3 == s4));//ahora son distintos

      //4.Internación después de concatenación
      String s6 = s3.intern();
      System.out.println("s6 (intern de s3) -> " + s6);
      System.out.println("s6 == s1 -> " + (s6 == s1));// false porque el contenido es diferente
    }
}