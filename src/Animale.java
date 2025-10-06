public abstract class Animale {
    protected String nome;
    protected String famiglia;
    protected int eta;
    
    Animale(String nome, String famiglia, int eta){
        this.nome = nome;
        this.famiglia = famiglia;
        this.eta = eta;
    }

    Animale(){
        this.nome = "";
        this.famiglia = "";
        this.eta = 0;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public void setFamiglia(String famiglia) {
        this.famiglia = famiglia;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEta() {
        return eta;
    }

    public String getFamiglia() {
        return famiglia;
    }
    public String getNome() {
        return nome;
    }

    public void dormi(){
        System.out.println("Zzz");
    }

    public abstract void verso();
    
    public abstract void mangia();

}
