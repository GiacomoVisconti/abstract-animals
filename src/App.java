public class App {
    public static void main(String[] args) throws Exception {
        Cane cane1 = new Cane();
        cane1.dormi();
        cane1.verso();
        cane1.mangia();

        Passerotto pass1 = new Passerotto();
        pass1.dormi();
        pass1.verso();
        pass1.mangia();

        Aquila aquila1 = new Aquila();
        aquila1.dormi();
        aquila1.verso();
        aquila1.mangia();

        Delfino delfino1 = new Delfino();
        delfino1.dormi();
        delfino1.verso();
        delfino1.mangia();

        delfino1.nuota();

        Main.faiNuotare(delfino1);


    }
}
