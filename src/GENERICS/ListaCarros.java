package GENERICS;

import java.util.ArrayList;
import java.util.List;

public class ListaCarros<T>{

    List<T> listaCarros = new ArrayList<>();


    public void addCarro(T t){
        listaCarros.add(t);
    }

    public void removeCarro(T t){
        listaCarros.remove(t);
    }

    public void showList(){
        for (T t : listaCarros){
            System.out.println(t);
        }
    }
}
