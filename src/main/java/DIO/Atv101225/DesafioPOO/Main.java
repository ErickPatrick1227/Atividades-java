package DIO.Atv101225.DesafioPOO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        BootCamp bootCamp = new BootCamp();
        bootCamp.setNome("BootCamp Java Developer\n");
        bootCamp.setDescricao("""
                Descrição do BootCamp Java Developer:\s
                Neste BootCamp, você aprenderá os fundamentos da linguagem Java,
                incluindo sintaxe, orientação a objetos, manipulação de coleções,
                e desenvolvimento de aplicações web. Prepare-se para se tornar um
                desenvolvedor Java completo!""");

        System.out.println("Bem-vindo ao " + bootCamp.getNome());
        System.out.println(bootCamp.getDescricao());
        System.out.println("Data de Início: " + bootCamp.getDataInicio().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Data de Término: " + bootCamp.getDataFim().format(DateTimeFormatter.ofPattern("dd/MM/yyy")) + "\n");

        Devs dev1 = new Devs("Alice");

        Cursos curso1 = new Cursos();
        curso1.setTitulo("Java Básico");
        curso1.setDescricao("Introdução ao Java");
        curso1.setCargaHoraria(8);

        Cursos curso2 = new Cursos();
        curso2.setTitulo("Java Avançado");
        curso2.setDescricao("Conceitos avançados de Java");
        curso2.setCargaHoraria(12);

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria de Java");
        mentoria1.setDescricao("Tire suas dúvidas sobre Java");
        mentoria1.setDataDaMentoria(LocalDate.now());


        BootCamp bootCamp2 = new BootCamp();
        bootCamp2.setNome("BootCamp Java Developer\n");
        bootCamp2.setDescricao("""
                Descrição do BootCamp Java Developer:\s
                Neste BootCamp, você aprenderá os fundamentos da linguagem Java,
                incluindo sintaxe, orientação a objetos, manipulação de coleções,
                e desenvolvimento de aplicações web. Prepare-se para se tornar um
                desenvolvedor Java completo!""");
        bootCamp2.getConteudos().add(curso1);
        bootCamp2.getConteudos().add(curso2);
        bootCamp2.getConteudos().add(mentoria1);

        Devs dev2 = new Devs("Bob");
        dev2.escreverBootCamp(bootCamp2);
        System.out.println("------------------------------------------------\n");
        System.out.println("Conteúdos Inscritos de " + dev2.getNome() + ": " + dev2.getConteudosInscritos() + "\n");
        dev2.progredir();
        dev2.progredir();
        System.out.println("------------------------------------------------\n");
        System.out.println("Conteúdos Inscritos de " + dev2.getNome() + ": " + dev2.getConteudosInscritos() + "\n");
        System.out.println("Conteudos Concluídos de " + dev2.getNome() + ": " + dev2.getConteudosConcluidos() + "\n");
        System.out.println("Total de XP: " + dev2.calcularTotalXp() + "\n");
        System.out.println("------------------------------------------------\n");

        dev1.escreverBootCamp(bootCamp2);
        System.out.println("Conteúdos Inscritos de " + dev1.getNome() + ": " + dev1.getConteudosInscritos() + "\n");
        dev1.progredir();
        System.out.println("------------------------------------------------\n");
        System.out.println("Conteúdos Inscritos de " + dev1.getNome() + ": " + dev1.getConteudosInscritos() + "\n");
        System.out.println("Conteudos Concluídos de " + dev1.getNome() + ": " + dev1.getConteudosConcluidos() + "\n");
        System.out.println("Total de XP: " + dev1.calcularTotalXp() + "\n");
        System.out.println("------------------------------------------------\n");

    }
}
