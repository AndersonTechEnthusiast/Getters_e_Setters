public class App {
    public static void main(String[] args) throws Exception {
        // cria uma instância da Classe Caneta
        Canetas caneta_1 = new Canetas();
        // seta valor no Modelo
        caneta_1.setModelo("Cristal Bic");
        // seta valor na Cor
        caneta_1.setCor("Azul");
        // seta valor na Carga
        caneta_1.setCarga(1);
        // seta valor na Ponta
        caneta_1.setPonta(0.5f);
        // chama o método
        caneta_1.destampar();
        caneta_1.status();
        caneta_1.rabiscar();
        caneta_1.status();
        caneta_1.tampar();
        caneta_1.status();
    }
}
