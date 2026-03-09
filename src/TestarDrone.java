public class TestarDrone {

    public static void main(String[] args){

        // cria uma instância de Drone
        Drone d1 = new Drone();

        // testando bateria
        d1.setBateria(50);

        // tentando decolar
        d1.decolar();

        // subir 10 metros
        d1.subir(10);

        // descer 5 metros
        d1.descer(5);


        // criando outro drone
        Drone d2 = new Drone();

        d2.setBateria(10); // bateria baixa

        d2.decolar(); // deve falhar por bateria baixa

    }
}