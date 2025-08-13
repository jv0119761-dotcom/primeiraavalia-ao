import java.util.Scanner;

class SiistemaEscola {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        double mediaSemestre1 = (notas[0] + notas[1] + notas[2] + notas[3]) / 4;
        double mediaSemestre2 = (notas[4] + notas[5] + notas[6] + notas[7]) / 4;

        double somaTotal = 0;
        for (double nota : notas) {
            somaTotal += nota;
        }
        double mediaFinal = somaTotal / 8;

        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Bimestre %d: %.2f%n", i + 1, mediasBimestrais[i]);
        }

        System.out.printf("\nMédia do 1º semestre: %.2f%n", mediaSemestre1);
        System.out.printf("Média do 2º semestre: %.2f%n", mediaSemestre2);
        System.out.printf("Média final: %.2f%n", mediaFinal);

        if (mediaFinal >= 6.0) {
            System.out.println("Situação: Aprovado ✅");
        } else {
            System.out.println("Situação: Reprovado ❌");
        }

        scanner.close();
    }
}
