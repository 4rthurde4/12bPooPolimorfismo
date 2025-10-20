public abstract class Animal {

    protected float peso;

    protected int idade;

    protected int membros;

    /*
    METODOS ABSTRATOS
     */

    public abstract void locomover();

    public abstract void alimentar();

    public abstract void emitirSom();

    /*
    GETTERS E SETTERS
     */

    public void setPeso(float peso) {
        this.peso = peso;//por que aqui a IDE ou o Java n'ao avisaram que e errado atribuir um inteiro a uma variavel(nao sei se se
        //pode chamar assim ou o correto seria apenas chamar de atributo) do tipo float? Quando digo que o retorno e int no setter ele reclama, por que nao aqu
    }

    public float getPeso(){
        return this.peso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getMembros() {
        return membros;
    }

    public void setMembros(int membros) {
        this.membros = membros;
    }
}
