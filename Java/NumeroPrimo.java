public class NumeroPrimo {
   public NumeroPrimo() {
   }

   public static void ehPrimo(int var0) {
      if (var0 < 2) {
         System.out.println("Não é primo");
      } else {
         for(int var1 = 2; var1 < var0; ++var1) {
            if (var0 % var1 == 0) {
               System.out.println("Não é primo");
               return;
            }
         }

         System.out.println("É primo");
      }
   }

   public static void main(String[] var0) {
      byte var1 = 5;
      ehPrimo(var1);
   }
}