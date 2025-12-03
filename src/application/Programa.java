package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;
import entities.Departament;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;

public class Programa {

	public static void main(String[] args) throws ParseException {

		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		System.out.println("Entre com o nome do departamento:");
		String departNome = sc.nextLine();
		System.out.println("Digite os dados do trabalhador ");
		System.out.print("Nome: ");
		String nomeTrabalhador = sc.nextLine();
		System.out.print("Level: ");
		String levelTrabalhador = sc.nextLine();
		System.out.print("Base salarial: ");
		double baseSalario = sc.nextDouble();

		Worker worker = new Worker(nomeTrabalhador, WorkerLevel.valueOf(levelTrabalhador), baseSalario,
				new Departament(departNome));

		System.out.println("Quantos contratos esse trabalhador vai ter? ");
		int numeroContrato = sc.nextInt();

		for (int i = 1; i <= numeroContrato; i++) {
			System.out.println("Entre com o " + i + " dado: ");

			System.out.println("Date (DD/MM/YYYY): ");
			Date contractDate = sdf.parse(sc.next());

			System.out.println("Valor por hora: ");
			double valorPorHora = sc.nextDouble();

			System.out.println("Duração(horas): ");
			int hora = sc.nextInt();

			HourContract contract = new HourContract(contractDate, valorPorHora, hora);
			worker.addContract(contract);
		}

		System.out.println();
		System.out.print("Entre com o mes e o ano para calcula o rendiemnto (MM/YYYY): ");
		String monthAndYear = sc.next();

		int month = Integer.parseInt(monthAndYear.substring(0, 2));
		int year = Integer.parseInt(monthAndYear.substring(3));

		System.out.println("Name: " + worker.getName());
		System.out.println("Departament: " + worker.getDepartament().getNome());
		System.out.println("Income for " + monthAndYear + ": " + String.format("%.2f", worker.income(year, month)));

		sc.close();

	}

}
