package GENERICS;

public class Gol implements Carros{
    String nome;
    Long velocidade;


    @Override
    public void addCarro() {

        System.out.println("GOL adicionado");
    }

    @Override
    public String toString() {
        return "Gol{" +
                "nome='" + nome + '\'' +
                ", velocidade=" + velocidade +
                '}';
    }
}
