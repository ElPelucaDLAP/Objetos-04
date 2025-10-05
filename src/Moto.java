public class Moto extends Vehiculo{
    private String cilindrado;
    public Moto (String marca,String modelo,String cilindrado){
        super(marca,modelo);
        this.cilindrado=cilindrado;
    }

    public String getCilindrado() {
        return cilindrado;
    }

    public void setCilindrado(String cilindrado) {
        this.cilindrado = cilindrado;
    }
    public void poneteCasto (){
        System.out.println("Ponete casco");
    }
}
