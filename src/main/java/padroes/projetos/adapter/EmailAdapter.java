package padroes.projetos.adapter;

public class EmailAdapter implements Notificador {

    private ServicoEmailExterno email;

    public EmailAdapter(ServicoEmailExterno email) {
        this.email = email;
    }

    @Override
    public void enviar(String destinatario, String mensagem) {
        email.despacharEmail(destinatario, "Notificação do sistema", mensagem);
    }
}