package prjsomarprogressao;


public class SomarProgressao {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int primeiro = 3;
        int razao = 3;
        int numeroTermos = 8;
        
        int termo = primeiro;
        int soma = 0;
        
        System.out.println("Progressao Geometrica por termo: ");
        
        for(int i = 1; i <= numeroTermos; i ++) {
            System.out.println("Termo" + i + ": " + termo);
            soma += termo;
            termo*= razao;
        }
        System.out.println("Soma dos " + numeroTermos + "termos = " + soma);
    }
    
}
