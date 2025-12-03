import br.com.dio.desafio.dominio.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição do curso de Java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso JavaScript");
        curso2.setDescricao("Descrição do curso de JavaScript");
        curso2.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria de Java");
        mentoria.setDescricao("Descrição da mentoria de Java");
        mentoria.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        // ---------------- Jackson ----------------
        Dev devJackson = new Dev();
        devJackson.setNome("Jackson");
        devJackson.inscreverBootcamp(bootcamp);

        System.out.println("\n====== PROGRESSO DO DEV: " + devJackson.getNome() + " ======");
        mostrarStatus(devJackson);

        devJackson.progredir();
        devJackson.progredir();

        System.out.println("\n--- Após Progresso ---");
        mostrarStatus(devJackson);

        // ---------------- Lissa ----------------
        Dev devLissa = new Dev();
        devLissa.setNome("Lissa");
        devLissa.inscreverBootcamp(bootcamp);

        System.out.println("\n\n====== PROGRESSO DO DEV: " + devLissa.getNome() + " ======");
        mostrarStatus(devLissa);

        devLissa.progredir();
        devLissa.progredir();
        devLissa.progredir();

        System.out.println("\n--- Após Progresso ---");
        mostrarStatus(devLissa);
    }

    private static void mostrarStatus(Dev dev) {
        System.out.println("\nConteúdos Inscritos:");
        dev.getConteudosInscritos().forEach(c -> System.out.println(" - " + c.getTitulo()));

        System.out.println("\nConteúdos Concluídos:");
        dev.getConteudosConcluidos().forEach(c -> System.out.println(" - " + c.getTitulo()));

        System.out.println("\nXP Total: " + dev.caucularTotalXp());
    }
}
