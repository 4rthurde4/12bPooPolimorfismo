public class Mamifero extends Animal{

    private String corPelo;

    /*
    SOBRESCRICAO E IMPLEMENTACAO DOS METODOS ABSTRATOS
     */

    @Override
    public void locomover(){
        System.out.println("Correndo.");
    }

    @Override
    public void alimentar() {
        System.out.println("Mamando.");
    }

    @Override
    public void emitirSom() {
        System.out.println("Som de Mamifero.");
    }

    /*
    GETTERS E SETTERS
     */

    public void setCorPelo(String corPelo){
        this.corPelo = corPelo;
    }

    public String getCorPelo (){
        return this.corPelo;
    }
}
