public class Delfino extends Animale implements Nuotatori{
    private float lunghezza;

    Delfino(String nome, String famiglia, int eta, float lunghezza){
        super(nome, famiglia, eta);
        this.lunghezza = lunghezza;
    }

    Delfino(){
        super();
        this.lunghezza = 0f;
    }

    public float getLunghezza() {
        return lunghezza;
    }

    public void setLunghezza(float lunghezza) {
        this.lunghezza = lunghezza;
    }

    @Override
    public void verso() {
        System.out.println("Verso del delfino, click");
    }

    @Override
    public void mangia() {
        System.out.println("Mangia: pesci");
    }

    @Override
    public void nuota() {
        System.out.println("Sto nuotando!!");
    }
}
