public class PruebaAuto {
    public static void main(String[] args) {
        
        Automovil autoMazda = new Automovil("Mazda", 2026, 240, Automovil.tipoCom.GASOLINA, Automovil.tipoAuto.CIUDAD);
        autoMazda.mostrar();
        autoMazda.setVelocidadActual(100);
        System.out.println("La velocidad actual es: " + autoMazda.velocidadActual);
        autoMazda.acelerar(20);
        System.out.println("La velocidad actual es: " + autoMazda.velocidadActual);
        autoMazda.desacelerar(50);
        System.out.println("La velocidad actual es: " + autoMazda.velocidadActual);
        autoMazda.frenar();
        System.out.println("La velocidad actual es: " + autoMazda.velocidadActual);
        autoMazda.desacelerar(50);
        System.out.println("La velocidad actual es: " + autoMazda.velocidadActual);
        autoMazda.acelerar(250);
        System.out.println("La velocidad actual es: " + autoMazda.velocidadActual);
        autoMazda.calcularTiempoLlegada(120);
        System.out.println("La velocidad actual es: " + autoMazda.calcularTiempoLlegada(120));
    }

    
}
