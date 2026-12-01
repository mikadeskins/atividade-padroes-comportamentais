package padroes.projetos.adapter;

public class SmsAdapter implements Notificador {

    private ServicoSMSExterno sms;

    public SmsAdapter(ServicoSMSExterno sms) {
        this.sms = sms;
    }

    @Override
    public void enviar(String destinatario, String mensagem) {
        sms.transmitirSms(destinatario, mensagem, true);
    }
}