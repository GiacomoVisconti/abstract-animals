public class Passerotto extends Animale implements Volatili {
    private String colorePiume;
    private float aperturaAlare;

    Passerotto(String nome, String famiglia, int eta, String colorePiume, float aperturaAlare){
        super(nome, famiglia, eta);
        this.colorePiume = colorePiume;
        this.aperturaAlare = aperturaAlare;
    }

    Passerotto(){
        super();
        this.colorePiume = "";
        this.aperturaAlare = 0f ;
    }

    public String getColorePiume() {
        return colorePiume;
    }

    public void setColorePiume(String colorePiume) {
        this.colorePiume = colorePiume;
    }

    public float getAperturaAlare() {
        return aperturaAlare;
    }

    public void setAperturaAlare(float aperturaAlare) {
        this.aperturaAlare = aperturaAlare;
    }

    @Override
    public void verso() {
        System.out.println("pio");
    }

    @Override
    public void mangia() {
        System.out.println("Mangia: vermi, insetti");
    }

    @Override
    public void vola() {
        System.out.println("Sto volando!!");
    }
}
