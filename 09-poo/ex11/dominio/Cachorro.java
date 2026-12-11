package ex11.dominio;

public class Cachorro extends Mamifero {

    public Cachorro(double peso, int idade, String membros, String corPelo) {
        super(peso, idade, membros, corPelo);
    }

    @Override
    public void locomover() {
        System.out.println("Um cachorro/cadela utiliza as patas para se locomover");
    }

    @Override
    public void alimentar() {
        System.out.println("Filhotes mamam, adultos utilizam os dentes para se alimentar");
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au au");
    }

    public void enterrarOsso() {
        System.out.println("Enterrando o osso");
    }

    // sobrecarga de métodos -> polimorfismo
    public void abanarRabo(String frase){
        if (frase.equalsIgnoreCase("Fofo") || frase.equalsIgnoreCase("Lindo") || frase.equalsIgnoreCase("Bonito")) {
            System.out.println("O rabo está abanando");
        } else if (frase.equalsIgnoreCase("Feio") || frase.equalsIgnoreCase("Horroroso") || frase.equalsIgnoreCase("Terrível")) {
            System.out.println("O cachorro está rosnando para você");
        } else {
            System.out.println("O rabo NÃO está abanando");
        }
    }
    public void abanarRabo(int hora, int minutos){
        if ((hora < 0 || hora > 23) || (minutos < 0 || minutos >= 60)) {
            System.out.println("Horário inválido");
        } else {
            if (hora >= 6 && hora <= 12) {
                System.out.println("O rabo está abanando");
            } else if (hora > 12 && hora < 18) {
                System.out.println("O rabo NÃO está abanando");
            } else {
                System.out.println("O cachorro está rosnando para você");
            }
        }
    }
    public void abanarRabo(boolean dono){
        if (!dono) {
            System.out.println("O cachorro está rosnando pra você");
            return;
        }
        System.out.println("O rabo está abanando");
    }
    public void abanarRabo(){
        // utiliza a variável declarada na classe abstrata
        if (idade < 0) {
            System.out.println("Idade inválida");
            return;
        }
        if (idade <= 2) {
            System.out.println("O rabo está abanando");
        } else if (idade <= 5) {
            System.out.println("O rabo NÃO está abanando");
        } else if (idade <= 25) {
            System.out.println("O cachorro está rosnando para você");
        } else {
            System.out.println("Impossível o cachorro ter essa idade");
        }
     }
}
