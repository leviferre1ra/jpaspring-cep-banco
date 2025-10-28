package br.edu.fatecpg.jpaspring;

import br.edu.fatecpg.jpaspring.model.Aluno;
import br.edu.fatecpg.jpaspring.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class JpaSpringApplication implements CommandLineRunner {

    @Autowired
    private AlunoRepository repository;

	public static void main(String[] args) {
		SpringApplication.run(JpaSpringApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Rodou!");
        Aluno levi = new Aluno("500.000.333-10","Levi");
        //repository.save(levi);

        List<Aluno> alunos = repository.findAll();
        alunos.forEach(System.out::println);
    }
}
