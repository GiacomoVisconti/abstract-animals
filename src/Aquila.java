public class Aquila extends Animale implements Volatili{
    
    private float lunghezzaArtigli;

    Aquila(String nome, String famiglia, int eta, float lunghezzaArtigli){
        super(nome, famiglia, eta);
        this.lunghezzaArtigli = lunghezzaArtigli;
    }
    Aquila(){
        super();
        this.lunghezzaArtigli = 0F;
    }

    public float getLunghezzaArtigli() {
        return lunghezzaArtigli;
    }

    public void setLunghezzaArtigli(float lunghezzaArtigli) {
        this.lunghezzaArtigli = lunghezzaArtigli;
    }

    @Override
    public void verso() {
        System.out.println("Strido");
    }

    @Override
    public void mangia() {
        System.out.println("Mangia: lepri");
    }

    @Override
    public void vola() {
        System.out.println("Sto volando!!");
    }
}
