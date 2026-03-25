public class Aves extends Animal{
    private boolean volar;
    public Aves (String especie, String alimentacion, String reproduccion, boolean volar){
        super(alimentacion,reproduccion, especie);
        this.volar=volar;

    }
    public boolean isVolar() {
        return volar;
    }
    public void setVolar(boolean volar) {
        this.volar = volar;
    }
    @Override
    public String toString() {

        return super.toString() +" | ¿Vuela?: " + (volar ? "Sí" : "No");
    }
}
