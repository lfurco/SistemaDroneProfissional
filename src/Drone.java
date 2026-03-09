public class Drone{

    // Atributos
    private String codigo;
    private float altura;
    private int bateria;
    private boolean emVoo;

    // Encapsulamento = Garantir metros correto
    public void setAltura(float a){
        if(a >= 0 && a <= 120){
            this.altura = a;
        }
        else{
            System.out.println("Altura Inválida!");
        }
    }

    // Bateria entre 0 a 100
    public void setBateria(int b){
        if(b >= 0 && b <= 100){
            this.bateria = b;
        }
        else{
            System.out.println("Bateria Inválida!");
        }
    }

    public void decolar(){
        if(this.bateria > 20 && this.testarMotores()){  // Se tiver pronto
            this.emVoo = true;      // Motor = True
            this.setAltura(2);      // Altura = 2 metros
            System.out.println("Delocar com Sucesso!");
        }
        else{
            System.out.println("Decolar não Completado!");
        }
    }

    // Metodo privado
    private boolean testarMotores(){
        System.out.println("Testando hélices...");
        System.out.println("Calibrando GPS...");

        int randomico = (int)(Math.random() * 10);

        if(randomico < 8){      // Se o Random for < 8
            return true;
        }
        else{
            return false;
        }
    }

    // Subir (float x)
    public void subir(float x){
        this.setAltura(this.altura + x);        // Soma
    }

    // Descer (float x)
    public void descer(float x){
        this.setAltura(this.altura - x);        // Descer
    }

}

