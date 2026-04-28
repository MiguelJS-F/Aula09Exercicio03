// Miguel José 
// 1261944632

public class App {

    public static int encontrarMaior(int[] array){
        
        int maior = array[0];

        for(int i : array){ 
            if(maior < i){
                maior = array[i];
            }
        }
        
        return maior ;
    }
    public static void main(String[] args) throws Exception {

        int numero[] = {1, 2, 33, 20, 8};

        System.err.println(encontrarMaior(numero));
    }
}
