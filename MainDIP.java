// Archivo: MainDIP.java
// Abstracción
interface Notificador {
    void enviar(String mensaje);
}

// Implementación concreta 1
class EmailNotificador implements Notificador {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando EMAIL: " + mensaje);
    }
}

// Implementación concreta 2
class SMSNotificador implements Notificador {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando SMS: " + mensaje);
    }
}

// Clase de alto nivel
class Alerta {
    private Notificador notificador;

    public Alerta(Notificador notificador) {
        this.notificador = notificador;
    }

    public void disparar(String mensaje) {
        notificador.enviar(mensaje);
    }
}

public class MainDIP {
    public static void main(String[] args) {
        // Podemos cambiar fácilmente la dependencia
        Alerta alertaEmail = new Alerta(new EmailNotificador());
        alertaEmail.disparar("Revisa tu correo");

        Alerta alertaSMS = new Alerta(new SMSNotificador());
        alertaSMS.disparar("Tienes un nuevo SMS");
    }
}
