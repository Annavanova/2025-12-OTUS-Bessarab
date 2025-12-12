package ru.otus.hw;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import ru.otus.hw.domain.Person;
import ru.otus.hw.domain.Student;
import ru.otus.hw.domain.TestResult;
import ru.otus.hw.service.IOService;
import ru.otus.hw.service.PersonService;
import ru.otus.hw.service.TestService;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("spring-context.xml");
		TestService testService = context.getBean(TestService.class);
		IOService ioService = context.getBean(IOService.class);

		ioService.printLine("Welcome to the testing application!");

		String firstName = ioService.readStringWithPrompt("Enter your first name: ");
		String lastName = ioService.readStringWithPrompt("Enter your last name: ");

		Student student = new Student(firstName, lastName);
		TestResult testResult = testService.executeTestFor(student);

		ioService.printFormattedLine("%nResults for %s:", student.getFullName());
		ioService.printFormattedLine("Correct answers: %d/%d",
				testResult.getRightAnswersCount(),
				testResult.getRightAnswersCount() +
						(testResult.getAnsweredQuestions().size() - testResult.getRightAnswersCount()));
	context.close();
	}

}
