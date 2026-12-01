package padroes.projetos.factory;
public class Main {
    public static void main(String[] args) {

        InterfaceFactory fabricaClaro = InterfaceFactory.getFactory("claro");

        Botao botaoClaro = fabricaClaro.criarBotao();
        System.out.println(botaoClaro.renderizar());

        CampoTexto campoTextoClaro = fabricaClaro.criarCampoTexto();
        System.out.println(campoTextoClaro.renderizar());

        
        InterfaceFactory fabricaEscuro = InterfaceFactory.getFactory("Escuro");

        Botao botaoEscuro = fabricaEscuro.criarBotao();
        System.out.println(botaoEscuro.renderizar());

        CampoTexto campoTextoEscuro = fabricaEscuro.criarCampoTexto();
        System.out.println(campoTextoEscuro.renderizar());
     }
}
