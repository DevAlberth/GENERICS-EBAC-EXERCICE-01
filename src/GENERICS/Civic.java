package GENERICS;

import java.sql.SQLOutput;

public class Civic implements Carros{

    String nome;
    Long velocidade;

    @Override
    public String toString() {
        return "Civic{" +
                "nome='" + nome + '\'' +
                ", velocidade=" + velocidade +
                '}';
    }


    @Override
    public void addCarro() {
        System.out.println("CIVIC ADICIONADO");
    }



    public static final class CivicBuilder {
        private String nome;
        private Long velocidade;

        public CivicBuilder() {
        }

        public static CivicBuilder aCivic() {
            return new CivicBuilder();
        }

        public CivicBuilder withNome(String nome) {
            this.nome = nome;
            return this;
        }

        public CivicBuilder withVelocidade(Long velocidade) {
            this.velocidade = velocidade;
            return this;
        }

        public Civic build() {
            Civic civic = new Civic();
            civic.nome = this.nome;
            civic.velocidade = this.velocidade;


            return civic;
        }
    }

}
