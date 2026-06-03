void main() {
    Scanner sc = new Scanner(System.in);
    double[] temperaturas = new double[10];
    double maior = 0, menor = 0, soma = 0, media = 0, pesquisa = 0;
    int escolha;
    boolean estaNaLista = false;

    for(int i = 0; i <= 9; i++){
        IO.println("Escreva a " + (i+1) + " temperatura");
        temperaturas[i] = sc.nextDouble();
        soma += temperaturas[i];
        if (menor == 0 || maior == 0){
            menor = temperaturas[i];
            maior = temperaturas[i];
        }
        if (temperaturas[i] > maior){
            maior = temperaturas[i];
        }
        if (temperaturas[i] < menor){
            menor = temperaturas[i];
        }
    }
    media = soma / temperaturas.length;
    IO.println("MÉDIA ARITIMÉTICA: " + media);
    IO.println("MENOR TEMPERATURA: " + menor);
    IO.println("MAIOR TEMPERATURA: " + maior);

    do {
        IO.println("\nO que você quer saber?\n" +
                "1- Pesquisar alguma temperatura\n" +
                "2- Temperaturas abaixo da média\n" +
                "3- Temperaturas invertidas\n" +
                "4- Sair");
        escolha = sc.nextInt();
        switch (escolha) {
            case 1:
                IO.println("Digite o temperatura em que quer pesquisar:");
                pesquisa = sc.nextDouble();
                for(int a = 0; a <= 9; a++){
                    if(pesquisa == temperaturas[a]){
                        estaNaLista = true;
                        break;
                    }else {
                        estaNaLista = false;
                    }
                }
                if(estaNaLista){
                    IO.println(pesquisa + " está na lista de temperaturas");
                }else {
                    IO.println(pesquisa + " não está na lista de temperaturas");
                }
                break;
            case 2:
                for(int i = 0; i <= 9; i++){
                    if (temperaturas[i] < media){
                        IO.println("TEMPERATURA ABAIXO MÉDIA: " + temperaturas[i]);
                    }
                }
                break;
            case 3:
                IO.println("As temperaturas invertidas ficam:");
                for (int i = temperaturas.length-1; i >= 0; i--){
                    IO.print(temperaturas[i] + "; ");
                }
                break;
            case 4:
                IO.println("Obrigado por ver nossa pesquisa!");
                break;
            default:
                IO.println("Escreva um número válido!");
                break;
        }
    }while(escolha != 4);
}