public class Mamiferos extends Animal{
    private String bioma;
    private boolean bipedo;
    public Mamiferos(String especie, String alimentacion, String reproduccion, String bioma, boolean bipedo){
        super(alimentacion, reproduccion, especie);
        this.bioma=bioma;
        this.bipedo=bipedo;
    }
    public String getBioma() {
        return bioma;
    }
    public void setBioma(String bioma) {
        this.bioma = bioma;
    }
    public boolean isBipedo() {
        return bipedo;
    }
    public void setBipedo(boolean bipedo) {
        this.bipedo = bipedo;
    }
    @Override
    public String toString() {
       
        return super.toString() + "\nBioma: "+ bioma +"\nBipedo: "+ bipedo;
    }

}
