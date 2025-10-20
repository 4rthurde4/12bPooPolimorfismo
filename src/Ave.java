public class Ave extends Animal{

    private String corPena;

    /*
    IMPLEMENTACAO E SOBRESCRICAO DOS METODOS ABSTRATOS
     */
    @Override
    public void locomover(){
        System.out.println("Voando.");
    }

    @Override
    public void alimentar() {
        System.out.println("Comendo frutas!");
    }

    @Override
    public void emitirSom() {
        System.out.println("Som de ave!");
    }

    /*
    METODO EXCLUSIVO DA CLASSE AVE(?) fazerNinho
     */
    public void fazerNinho(){
        System.out.println("Construiu um ninho!");
    }

    /*
    GETTERS E SETTERS
     */

    public void setCorPena(String corPena){
        this.corPena = corPena;
    }

    public String getCorPena(){
        return this.corPena;
    }

}
