package intro;
public class vetor01 {
     public static void main(String[] args) throws Exception {
          int[] vetor = {10, 20, 30, 40, 50};
          System.out.println("---Percorrendo o vetor com o loop FOR tradicional---");
          for (int i = 0; i < vetor.length; i++) {
               System.out.println(vetor[i]);
          }
     }
}
