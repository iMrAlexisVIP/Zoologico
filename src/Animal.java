public class Animal {
 private String alimentacion,reproduccion, especie;
    public Animal ( String especie, String alimentacion, String reproduccion ){
        this.especie=especie;
        this.alimentacion= alimentacion;
        this.reproduccion=reproduccion;
        
    }
    public String getAlimentacion() {
        return alimentacion;
    }
    public void setAlimentacion(String alimentacion) {
        this.alimentacion = alimentacion;
    }
    public String getReproduccion() {
        return reproduccion;
    }
    public void setReproduccion(String reproduccion) {
        this.reproduccion = reproduccion;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    @Override
    public String toString() {
        
        return "Especie "+ especie + "\nReproduccion " + reproduccion + "\nAlimentacion " + alimentacion;
    } 
}
