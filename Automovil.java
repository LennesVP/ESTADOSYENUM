public class Automovil {
    String marca;
    int modelo;
    int velocidadMaxima;
    int velocidadActual=0;
    public enum tipoCom{
        GASOLINA,
        BIOETANO,
        DIESEL,
        BIODIESEL,
        GAS_NATURAL
    }
    tipoCom tipoCombustible;
    public enum tipoAuto{
        CIUDAD,
        COMPACTO,
        SUBCOMPACTO,
        FAMILIAR,
        EJECUTIVO,
        SUV
    }
    public tipoAuto tipoAutomovil;
    public Automovil(String marca, int modelo, int velocidadMaxima, Automovil.tipoCom tipoCombustible,
            Automovil.tipoAuto tipoAutomovil) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
        this.tipoCombustible = tipoCombustible;
        this.tipoAutomovil = tipoAutomovil;
    }


    public int getVelocidadActual() {
        return velocidadActual;
    }
    public void setVelocidadActual(int velocidadActual) {
        this.velocidadActual = velocidadActual;
    }

    public void acelerar(int incremento){
        if((velocidadActual + incremento) <= this.velocidadMaxima){
            velocidadActual = velocidadActual+incremento;
        } else {
            velocidadActual = velocidadMaxima;
            System.out.println("No se puede acelerar por encima de la velocidad maxima: ");
        }
    }

    public void desacelerar(int decremento){
        if((velocidadActual + decremento)>0 ){
            velocidadActual = velocidadActual+decremento;
        } else {
            velocidadActual = velocidadMaxima;
            System.out.println("No se puede desacelerar por debajo de cero: ");
        }
    }
    
    public void frenar(){
        velocidadActual = 0;
    }

    public double calcularTiempoLlegada(int distancia){
        return distancia/velocidadActual;
    }

    public void mostrar(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidad Maxima: " + velocidadMaxima);
        System.out.println("Tipo de Combustible: " + tipoCombustible);
        System.out.println("Tipo de Automovil: " + tipoAutomovil);
    }
}
