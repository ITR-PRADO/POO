Actividades prácticas: Programación orientada a objetos
Hemos preparado una serie de ejercicios diseñados para reforzar conceptos clave de la programación orientada a objetos (POO). El objetivo es aplicar la teoría vista en los módulos interactivos a problemas prácticos. Puedes resolverlos en el lenguaje de programación con el que te sientas más cómodo (Java, C#, TypeScript, etc.).

📥 Actividad 1: Encapsulación y abstracción - Refactorización de una clase de usuario

Contexto: Tienes una UserProfileclase que gestiona datos de usuario. Actualmente, su diseño es deficiente: todos sus datos son públicos y mezcla la lógica de datos con la lógica de exportación. Tu misión es refactorizarla aplicando los principios de encapsulación y abstracción.

Código inicial (elija su idioma):

Java:

public class UserProfile {
    public String username;
    public String email;
    public String password; // Very insecure!

    public void displayProfile() {
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
    }

    public void exportToJSON() {
        // Logic to export to JSON...
        System.out.println("{\"username\": \"" + username + "\"}");
    }
}
Mecanografiado:

class UserProfile {
    username: string;
    email: string;
    password; // Very insecure!

    displayProfile(): void {
        console.log(`Username: ${this.username}`);
        console.log(`Email: ${this.email}`);
    }

    exportToJSON(): void {
        // Logic to export to JSON...
        console.log(`{"username": "${this.username}"}`);
    }
}
DO#:

public class UserProfile {
    public string Username;
    public string Email;
    public string Password; // Very insecure!

    public void DisplayProfile() {
        Console.WriteLine($"Username: {Username}");
        Console.WriteLine($"Email: {Email}");
    }

    public void ExportToJSON() {
        // Logic to export to JSON...
        Console.WriteLine($"{{\"username\": \"{Username}\"}}");
    }
}
Tus tareas:

Aplicar encapsulación:

Convierta todos los campos ( username, email, password) a privados.

Crea métodos públicos (getters y setters) para acceder y modificar los campos.

En el configurador de correo electrónico, agregue una validación simple (por ejemplo, que contenga un @).

En el gestor de contraseñas, añade una validación de seguridad (por ejemplo, que tenga más de 8 caracteres). Si no cumple los requisitos, genera una excepción o muestra un error.

Aplicar abstracción:

La responsabilidad de la "exportación" no corresponde a la UserProfileclase.

Crea una interfaz o clase abstracta llamada IProfileExporterque defina un export(profile: UserProfile)método.

Crea dos clases concretas que implementen esa interfaz: JsonProfileExportery XmlProfileExporter.

Traslada la lógica de exportación correspondiente a cada una de estas nuevas clases.

Elimine el exportToJSONmétodo de la UserProfileclase.

Resultado esperado: Una UserProfileclase que protege sus datos y solo es responsable de gestionarlos, y un sistema de exportación flexible y desacoplado.

🧬 Actividad 2: Herencia y polimorfismo - Sistema de notificación

Contexto: Necesitas crear un sistema que pueda enviar diferentes tipos de notificaciones (correo electrónico, SMS, notificaciones push). Quieres poder procesar una lista de notificaciones de forma uniforme, independientemente del tipo específico de cada una.

Tus tareas:

Crear la jerarquía de clases:

Crea una clase base (o abstracta) llamada Notification. Debe tener propiedades como recipienty , y un método messageabstracto .send()

Crea tres clases derivadas: EmailNotification, SmsNotification, y PushNotification.

Cada clase derivada debe implementar el send()método de una manera específica. Por ejemplo, EmailNotificationpodría imprimir en la consola "Enviando correo electrónico a [destinatario]: [mensaje].

Demostrar polimorfismo:

Crea una NotificationServiceclase con un sendBatch(notifications: List<Notification>)método.

Dentro de sendBatch, itere sobre la lista de notificaciones y llame al send()método de cada objeto.

En tu programa principal, crea una lista que contenga instancias de EmailNotification, SmsNotification, y PushNotification.

Pasa esta lista al sendBatchmétodo y observa cómo send()se ejecuta el método correcto para cada tipo de notificación.

Resultado esperado: Un sistema donde se puedan agregar nuevos tipos de notificaciones en el futuro (por ejemplo, SlackNotification) sin tener que modificar la NotificationServiceclase.

🧩 Actividad 3: Composición vs. Herencia - Modelado de Personajes de Videojuegos

Contexto: Estás diseñando un sistema de personajes para un videojuego. Un personaje puede atacar y moverse de diferentes maneras. Un guerrero podría atacar con una espada, un mago con un hechizo. Además, algunos personajes podrían ser capaces de volar.

Tus tareas:

Parte A - El problema de la herencia (Análisis):

Imagina que comienzas con una Characterclase y creas subclases como Warriory Mage. 

Ahora necesitas un personaje FlyingWarrior. ¿Cómo lo modelarías? ¿Y si más adelante necesitas uno Warriorque también pueda lanzar hechizos?

Pregunta: Escriba 1 o 2 párrafos explicando por qué la herencia se vuelve problemática en este escenario (piense en la explosión de clases o la herencia múltiple).

Parte B - La solución de composición (Implementación):

Refactoriza el diseño utilizando "composición sobre herencia".

Crea una Characterclase que no tenga subclases.

Crea interfaces para comportamientos, por ejemplo: IAttackBehaviorcon un attack()método y IMovementBehaviorcon un move()método.

Cree clases concretas para cada comportamiento: SwordAttack, MagicAttack, WalkingMovement, FlyingMovement.

La Characterclase tendrá una instancia de IAttackBehaviory una de IMovementBehavior.

Crea un constructor Characterdonde puedas "inyectar" los comportamientos deseados.

Instancie un FlyingWarriorcreando un new Character()y pasándole new SwordAttack()y new FlyingMovement().

Resultado esperado: Un sistema de personajes flexible donde se puedan crear nuevas combinaciones de comportamientos sin modificar la jerarquía de clases, demostrando el poder de la composición.

Modo de envío: Enlace a un repositorio de GitHub con las respuestas a cada pregunta.