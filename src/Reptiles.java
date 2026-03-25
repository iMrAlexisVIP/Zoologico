public class Reptiles extends Animal {
    private String bioma;
    public Reptiles(String especie, String alimentacion, String reproduccion, String bioma){
        super(alimentacion, reproduccion, especie);
        this.bioma=bioma;
    }
    public String getBioma() {
        return bioma;
    }
    public void setBioma(String bioma) {
        this.bioma = bioma;
    }
    @Override
    public String toString() {
        
        return super.toString() + "\nBioma: " + bioma ;
    }

}
