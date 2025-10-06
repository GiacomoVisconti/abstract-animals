public class Cane extends Animale implements Nuotatori{
    private String coloreDelPelo;
    private String razza;

    Cane(String nome, String famiglia, int eta, String coloreDelPelo, String razza) {
        super(nome, famiglia, eta);
        this.coloreDelPelo = coloreDelPelo;
        this.razza = razza;
    }

    Cane() {
        super();
        this.coloreDelPelo = "";
        this.razza = "";
    }

    public void setColoreDelPelo(String coloreDelPelo) {
        this.coloreDelPelo = coloreDelPelo;
    }

    public void setRazza(String razza) {
        this.razza = razza;
    }

    public String getColoreDelPelo() {
        return coloreDelPelo;
    }

    public String getRazza() {
        return razza;
    }

    @Override
    public void verso() {
        System.out.println("Bau");
        
    }

    @Override
    public void mangia() {
        System.out.println("Mangia: croccantini");
    }

    @Override
    public void nuota() {
        System.out.println("Sto nunotando!!");
    }
    
}
