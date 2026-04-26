import models.*;

void main() {
    Veiculo veiculo =new Veiculo();

    System.out.println("Veiculo:");
    veiculo.setAno("2013");
    veiculo.setDiaria(60);
    veiculo.setModelo("tal");
    veiculo.setMarca("toiota");
    System.out.println("Ano do veiculo: "+veiculo.getAno()+"\n"+"Marca: "+veiculo.getMarca()+"\n"+"Modelo: "+veiculo.getModelo() +"\n"+"Diaria: "+veiculo.getDiaria()+"\n"+"exemplo"+"apos 3 dias"+"\n"+veiculo.calcularCustoLocao(3)+"\n");
    Carro carro =new Carro();

    System.out.println("Carro 1");
    carro.setPortas(4);
    carro.setTipocombustivel("flex");
    carro.setAno("2020");
    carro.setModelo("ronda");
    carro.setDiaria(23);
    carro.setMarca("algo");
    System.out.println("Ano do carro: "+carro.getAno()+"\n"+"Marca: "+carro.getMarca()+"\n"+"Modelo: "+carro.getModelo() +"\n"+"Diaria: "+carro.getDiaria()+"\n"+"exemplo: "+"apos 3 dias"+"\n"+carro.calcularCustoLocao(3)+"\n"+"Tipos de combustivel: "+carro.getTipocombustivel()+"\n"+"Portas: "+carro.getPortas()+"\n");

    Carro carro1 =new Carro();

    System.out.println("Carro 2");
    carro1.setPortas(2);
    carro1.setTipocombustivel("gasolilha");
    carro1.setAno("2008");
    carro1.setModelo("ron");
    carro1.setDiaria(13);
    carro1.setMarca("lio");
    System.out.println("Ano do carro"+carro1.getAno()+"\n"+"Marca: "+carro1.getMarca()+"\n"+"Modelo: "+carro1.getModelo()+"\n"+"Diaria: "+carro1.getDiaria()+"\n"+"exemplo: "+"apos 3 dias"+"\n"+carro1.calcularCustoLocao(3)+"\n"+"Tipos de combustivel: "+carro1.getTipocombustivel()+"\n"+"Portas: "+carro1.getPortas()+"\n");

    Carro carro2 =new Carro();

    System.out.println("Carro 3");
    carro2.setPortas(2);
    carro2.setTipocombustivel("gasolilha");
    carro2.setAno("2008");
    carro2.setModelo("ron");
    carro2.setDiaria(13);
    carro2.setMarca("lio");
    System.out.println("Ano do carro"+carro2.getAno()+"\n"+"Marca: "+carro2.getMarca()+"\n"+"Modelo: "+carro2.getModelo()+"\n"+"Diaria: "+carro2.getDiaria()+"\n"+"exemplo: "+"apos 3 dias"+"\n"+carro2.calcularCustoLocao(3)+"\n"+"Tipos de combustivel: "+carro2.getTipocombustivel()+"\n"+"Portas: "+carro2.getPortas()+"\n");

    Moto moto1 =new Moto();

    System.out.println("Moto");
    moto1.setAno("2012");
    moto1.setDiaria(60);
    moto1.setModelo("tal");
    moto1.setMarca("toiota");
    moto1.setCilindradas("123");
    moto1.setTipoPartida("eletrica");
    System.out.println("Ano da moto: "+moto1.getAno()+"\n"+"Marca: "+moto1.getMarca()+"\n"+"Modelo: "+moto1.getModelo() +"\n"+"Diaria: "+moto1.getDiaria()+"\n"+"exemplo: "+"apos 3 dias"+"\n"+moto1.calcularCustoLocao(3)+"\n"+"Cilindradas: "+moto1.getCilindradas()+"\n"+"Tipo de partida: "+moto1.getTipoPartida());
}
