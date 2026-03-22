import java.time.LocalDateTime;

public class MainMedico {
    public static void main(String[] args) {

        Medico medico = new Medico(1, "Dr. João", "Cardiologia");
        Paciente paciente = new Paciente(1, "Maria", "123.456.789-00");

        LocalDateTime data = LocalDateTime.of(2026, 5, 20, 10, 0);

        Consulta consulta = new Consulta(data, 200.0, medico, paciente);

        System.out.println(consulta.toString());
    }
}