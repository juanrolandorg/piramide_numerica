public class App {
    public static void main(String[] args) throws Exception {
       System.out.println("Por favor introduzca la entrada de la piramide");
       int alturaPedida = Integer.parseInt(System.console().readLine());

       int altura =1;
       int hueco = alturaPedida -1;
       int i =0;

       while (altura <= alturaPedida) {
        for (i=1; i<=hueco; i++){
            System.out.print(" ");
        }
        for (i=1; i < altura; i++){
            System.out.print(i);
        }
        for (i= altura; i>0; i--){
            System.out.print(i);
        }
        System.out.println("");
        altura++;
        hueco--;

       }
    }
}
