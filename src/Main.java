import GENERICS.Carros;
import GENERICS.Civic;
import GENERICS.Gol;
import GENERICS.ListaCarros;

public class Main {
    public static void main(String[] args) {

        Carros civic = new Civic();
        Carros gol = new Gol();


        Civic.CivicBuilder build = new Civic.CivicBuilder();

        build.withNome("Civic preto");
        build.withVelocidade(115L);
        build.build();

        ListaCarros<Object> carList = new ListaCarros<>();

        carList.addCarro(civic);
        carList.addCarro(gol);
        carList.addCarro(gol);
        carList.addCarro(build.build());


        System.out.println(build.build());

        carList.showList();


    }
}