package padroes.projetos.factory;
public class BotaoClaro implements Botao {
    
    @Override 
    public String renderizar() { 
        return "[Botao | tema claro]"; 
    }
}
