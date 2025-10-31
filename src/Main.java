public class Main {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.marca = "Hyundai";
        carro.modelo = "HB20";
        carro.setAno(2016);
        carro.numeroPortas = 4;

        Moto moto = new Moto();
        moto.marca = "Yamaha";
        moto.modelo = "YZF R1";
        moto.setAno(2018);
        moto.setCilindrada(998);

        System.out.println(carro.informacoesVeiculo());
        System.out.println(moto.informacoesVeiculo());
    }
}