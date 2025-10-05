public class Main {
    public static void main(String[] args) {
        //Crea una clase Vehículo con los atributos marca y modelo, y un método arrancar(). Luego crea dos clases
        // que hereden de la misma: Auto y Moto. El auto tendrá un método adicional, abrirBaul(), y la moto tendrá adicional el método solicitarUsoDeCasco().
        Moto zanellaAKA = new Moto("Zanella","AKA","110");
        Auto reno12 =  new Auto("Renault","R12",4);
        //alto auto
        zanellaAKA.arrancar();
        reno12.arrancar();
        zanellaAKA.poneteCasto();
        reno12.abriVaul();
    }
}