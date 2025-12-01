import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
//        var scanner = new Scanner(System.in);
//        System.out.println("Informe seu nome:");
//        var name = scanner.next();
//        System.out.println("Infome sua idade:");
//        var age = scanner.nextInt();
//        System.out.println("Você é emancipado? (s/n)");
//        var isEmancipated = scanner.next().equalsIgnoreCase("s");

//        if (age >= 18) {
//            System.out.println("Bom dia");
//            System.out.printf("%s, você tem %s anos, você pode dirigir \n", name, age);
//        } else if(age >= 16 && age < 18 && isEmancipated) {
//            System.out.printf("%s, apesar de você ter %s anos, você é emancipado e pode dirigir\n", name, age);
//        } else {
//            System.out.printf("%s, você tem %s anos, você não pode dirigir \n", name, age);
//        }

        // ou

//        var canDrive = (age >= 18) || (age >= 16 && isEmancipated);
//        var message = canDrive ?
//                name + ", você pode dirigir \n":
//                name + "você não pode dirigir\n";
//      System.out.println(message);


//        System.out.println("Fim da execução");

//        var scanner = new Scanner(System.in);
//        System.out.println("Informe um número de 1 a 7");
//        var option = scanner.nextInt();
//        switch (option){
//            case 1:
//            case 7:
//                System.out.println("Final de semana");
//                break;
//            case 2:
//                System.out.println("Segunda");
//                break;
//            case 3:
//                System.out.println("Terça");
//                break;
//            case 4:
//                System.out.println("Quarta");
//                break;
//            case 5:
//                System.out.println("Quinta");
//                break;
//            case 6:
//                System.out.println("Sexta");
//                break;
//            default:
//                System.out.println("Opção inválida");
//        }

//        var scanner = new Scanner(System.in);
//        System.out.println("Informe um número de 1 a 7");
//        var option = scanner.nextInt();
//        switch (option){
//            case 1 -> System.out.println("Domingo");
//            case 2 -> System.out.println("Segunda");
//            case 3 -> System.out.println("Terça");
//            case 4 -> System.out.println("Quarta");
//            case 5 -> System.out.println("Quinta");
//            case 6 -> System.out.println("Sexta");
//            case 7 -> System.out.println("Sábado");
//            default -> System.out.println("Opção Inválida");
//        }

        //ou

//        var scanner = new Scanner(System.in);
//        System.out.println("Informe um número de 1 a 7");
//        var option = scanner.nextInt();
//        var message = switch (option){
//            case 1, 7 -> "Domingo";
//            case 2 -> "Segunda";
//            case 3 -> "Terça";
//            case 4 -> "Quarta";
//            case 5 -> "Quinta";
//            case 6 -> "Sexta";
//            case 7 -> "Sábado";
//            default -> "Opção Inválida";
//        };
//        System.out.println(message);

        // melhorando

//        var scanner = new Scanner(System.in);
//        System.out.println("Informe um número de 1 a 7");
//        var option = scanner.nextInt();
//        var message = switch (option){
//            case 1, 7 -> {
//                var day = option == 1 ? "Domingo" : "Sábado";
//                yield String.format("Hoje é %s, fim de semana", day);
//            }
//            case 2 -> "Segunda";
//            case 3 -> "Terça";
//            case 4 -> "Quarta";
//            case 5 -> "Quinta";
//            case 6 -> "Sexta";
//            default -> "Opção Inválida";
//        };
//        System.out.println(message);

//        var scanner = new Scanner(System.in);
//        for (var i = 1; i < 100; i ++){
//            System.out.println(i)
//        }

        // par
//        for (var i = 2; i>=0; i+=2){
//            if (i >= 100) break;
//            System.out.println(i);
//        }

        // ímpar
//        for (var i = 0; i <= 100; i++){
//            if (i % 2 == 0) {
//                continue;
//            }
//            System.out.println(i);
//        }

//        for (var i = 0;i < args.length;i++){
//            System.out.println(args[i]);
//        }
        // ou
//        for (var arg : args){
//            System.out.println(arg);
//        }
//        for (var i = 0;i < args.length;i++){
//            System.out.println((i + 1) + "-" + args[i]);
//        }

//        var scanner = new Scanner(System.in);
//        var name = "";
//        do {
//            System.out.println("Informe um nome");
//            name = scanner.next();
//            System.out.println(name);
//
//            if(name.equalsIgnoreCase("exit")) break;
//        } while (true);
        // ou
//        var scanner = new Scanner(System.in);
//        var name = "";
//        while (!name.equalsIgnoreCase("exit")) {
//            System.out.println("Informe um nome");
//            name = scanner.next();
//            System.out.println(name);
//        }

// um ou outro:
//        var i = 0;
//        while (args.length > i){
//            System.out.println(args[i]);
//            i++;
//        }
//        System.out.println("==========================");
//        i = 0;
//        do {
//            System.out.println(args[i]);
//            i++;
//        } while(args.length > i);


        // exercícios:

//        var scanner = new Scanner(System.in);
//        System.out.println("Escolha um número inteiro");
//        var number = scanner.nextInt();
//        System.out.println("Tabuada de " + number + ":");
//
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(number + " x " + i + " = " + (number * i));
//        }

//        var scanner = new Scanner(System.in);
//        System.out.println("escreva sua altura");
//        var height = scanner.nextInt();
//        System.out.println("escreva seu peso");
//        var weight = scanner.nextInt();
//        for (int i = 0; i <= 0; i++) {
//            var imc = weight / (height * height);
//            if (imc < 18.5) {
//                System.out.println("Abaixo do peso");
//            } else if (imc > 18.5 && imc < 24.9) {
//                System.out.println("Peso ideal");
//            } else if (imc > 25 && imc < 29.9) {
//                System.out.println("Levemente acima do peso");
//            } else if (imc > 30 && imc < 34.9) {
//                System.out.println("Obesidade Grau I");
//            } else if (imc > 35 && imc < 39.9) {
//                System.out.println("Obesidade Grau II (Severa)");
//            } else if (imc > 40) {
//                System.out.println("Obesidade Grau III (Mórbida)");
//            }
//        }

//        var scanner = new Scanner(System.in);
//        System.out.print("Digite o primeiro número: ");
//        int number1 = scanner.nextInt();
//        System.out.print("Digite o segundo número (maior que o primeiro): ");
//        int number2 = scanner.nextInt();
//        if (number2 <= number1) {
//            System.out.println("Erro: o segundo número deve ser maior que o primeiro!");
//            return;
//        }
//        System.out.print("Digite 'par' ou 'impar': ");
//        String opcao = scanner.next().toLowerCase();
//        if (!opcao.equals("par") && !opcao.equals("impar")) {
//            System.out.println("Opção inválida!");
//            return;
//        }
//        System.out.println("\nNúmeros " + opcao + " entre " + number1 + " e " + number2 + " em ordem decrescente:");
//        for (int i = number2; i >= number1; i--) {
//            if (opcao.equals("par") && i % 2 == 0) {
//                System.out.println(i);
//            } else if (opcao.equals("impar") && i % 2 != 0) {
//                System.out.println(i);
//            }
//        }


        var scanner = new Scanner(System.in);
        System.out.println("Informe um numero");
        var number = scanner.nextInt();
        var keepVerify = true;
        while (keepVerify){
            System.out.println("Informe o numero para verificação");
            var toVerify = scanner.nextInt();
            keepVerify = toVerify % number == 0;
            if (toVerify < number){
                System.out.printf("Infome o número maior que %s\n", number);
                continue;
            }
            var result = toVerify % number;
            keepVerify = toVerify % number == 0;
            System.out.printf("%s %s %s = %s \n", toVerify, number, result);
            if (result != 0) break;
        }

    }

}
