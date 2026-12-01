package padroes.projetos.adapter;

public class Main {
    public static void main(String[] args){
        
        CentralNotificacoes central = new CentralNotificacoes();

        Notificador interno = new NotificadorInterno();
        central.notificar(interno, "usuario123", "Bem-vindo ao sistema!");

        Notificador email = new EmailAdapter(new ServicoEmailExterno());
        central.notificar(email,"expedito@gmail.com","Hello world!");

        Notificador sms = new SmsAdapter(new ServicoSMSExterno());
        central.notificar(sms,"4002-8922","Ligue agora, ganhe já");
    }
}
