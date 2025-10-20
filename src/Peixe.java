public class Peixe extends Animal{
   private String corEscama;

   public void soltarBolha(){
       System.out.println("Soltou UMA bolha.");
   }
 /*
 IMPLEMENTACAO E SOBRESCRICAO DOS METODOS ABSTRATOS
  */
    @Override
    public void locomover(){
        System.out.println("Nadando.");
    }

    @Override
    public void alimentar() {
        System.out.println("Comendo substancias.");
    }

    @Override
    public void emitirSom() {
        System.out.println("Peixe nao faz som.");
    }

    /*
    GETTERS E SETTERS
     */

    public void setCorEscama(String corEscama){
        this.corEscama = corEscama;

    }

    public String getCorEscama(){
        return this.corEscama;
    }
}
