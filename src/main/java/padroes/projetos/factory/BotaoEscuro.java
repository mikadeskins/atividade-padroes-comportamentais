package padroes.projetos.factory;
public class BotaoEscuro implements Botao {
    
    @Override 
    public String renderizar() { 
        return "[Botao | tema escuro]"; 
    }
}